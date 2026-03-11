package com.smartcart.orderservice.controller;

import com.smartcart.orderservice.dto.OrderRequest;
import com.smartcart.orderservice.dto.OrderResponse;
import com.smartcart.orderservice.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public OrderResponse create(
            @RequestBody OrderRequest request){

        return orderService.createOrder(request);
    }
}