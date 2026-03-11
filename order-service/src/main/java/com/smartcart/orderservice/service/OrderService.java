package com.smartcart.orderservice.service;

import com.smartcart.orderservice.client.ProductClient;
import com.smartcart.orderservice.config.RabbitConfig;
import com.smartcart.orderservice.dto.OrderItemRequest;
import com.smartcart.orderservice.dto.OrderRequest;
import com.smartcart.orderservice.dto.OrderResponse;
import com.smartcart.orderservice.dto.ProductResponse;
import com.smartcart.orderservice.entity.Order;
import com.smartcart.orderservice.entity.OrderItem;
import com.smartcart.orderservice.event.OrderCreatedEvent;
import com.smartcart.orderservice.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    @Value("${rabbit.activity.exchange}")
    private String activityExchange;
    @Value("${rabbit.activity.routingKey}")
    private String activityRoutingKey;

    private final OrderRepository orderRepository;
    private final ProductClient productClient;
    private final RabbitTemplate rabbitTemplate;

    public OrderResponse createOrder(OrderRequest request){

        List<OrderItem> items = new ArrayList<>();

        double total = 0;

        for(OrderItemRequest itemReq : request.getItems()){

            ProductResponse product =
                    productClient.getProduct(
                            itemReq.getProductId()
                    );

            OrderItem item = OrderItem.builder()
                    .productId(product.getId())
                    .productName(product.getName())
                    .quantity(itemReq.getQuantity())
                    .price(product.getPrice())
                    .build();

            total += product.getPrice() *
                    itemReq.getQuantity();

            items.add(item);
        }

        Order order = Order.builder()
                .userEmail(request.getUserEmail())
                .status("CREATED")
                .createdAt(LocalDateTime.now())
                .totalAmount(total)
                .build();

        items.forEach(i -> i.setOrder(order));

        order.setItems(items);

        orderRepository.save(order);

        rabbitTemplate.convertAndSend(
                activityExchange,
                activityRoutingKey,
                new OrderCreatedEvent(order.getId(),total)
        );

        log.info("Order created {}",order.getId());

        return OrderResponse.builder()
                .orderId(order.getId())
                .totalAmount(total)
                .status(order.getStatus())
                .build();
    }
}
