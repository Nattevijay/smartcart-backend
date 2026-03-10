package com.smartcart.productservice.service;

import com.smartcart.productservice.dtos.ProductRequest;
import com.smartcart.productservice.dtos.ProductResponse;
import com.smartcart.productservice.entity.Category;
import com.smartcart.productservice.entity.Product;
import com.smartcart.productservice.event.ProductCreatedEvent;
import com.smartcart.productservice.repository.CategoryRepository;
import com.smartcart.productservice.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {

    @Value("${rabbit.activity.exchange}")
    private String activityExchange;
    @Value("${rabbit.activity.routingKey}")
    private String activityRoutingKey;

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final RabbitTemplate rabbitTemplate;

    public ProductResponse create(ProductRequest request){

        Category category =
                categoryRepository.findById(request.getCategoryId())
                        .orElseThrow(() ->
                                new RuntimeException("Category not found"));

        Product product = Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .stock(request.getStock())
                .category(category)
                .build();

        productRepository.save(product);

        rabbitTemplate.convertAndSend(
                activityExchange,
                activityRoutingKey,
                new ProductCreatedEvent(product.getId(),product.getName())
        );

        log.info("Product created {}",product.getName());

        return mapToDto(product);
    }

    public Page<ProductResponse> getProducts(
            int page,
            int size,
            String sort
    ){

        Pageable pageable =
                PageRequest.of(page,size, Sort.by(sort));

        return productRepository.findAll(pageable)
                .map(this::mapToDto);
    }

    public Page<ProductResponse> search(
            String keyword,
            int page,
            int size
    ){

        Pageable pageable = PageRequest.of(page,size);

        return productRepository
                .findByNameContainingIgnoreCase(keyword,pageable)
                .map(this::mapToDto);
    }

    private ProductResponse mapToDto(Product product){
        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .stock(product.getStock())
                .category(product.getCategory().getName())
                .build();
    }

}
