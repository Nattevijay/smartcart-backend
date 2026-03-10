package com.smartcart.productservice.controller;

import com.smartcart.productservice.dtos.ProductRequest;
import com.smartcart.productservice.dtos.ProductResponse;
import com.smartcart.productservice.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ProductResponse create(
            @RequestBody ProductRequest request){

        return productService.create(request);
    }

    @GetMapping
    public Page<ProductResponse> getProducts(

            @RequestParam(defaultValue="0") int page,
            @RequestParam(defaultValue="10") int size,
            @RequestParam(defaultValue="id") String sort

    ){

        return productService.getProducts(page,size,sort);
    }

    @GetMapping("/search")
    public Page<ProductResponse> search(

            @RequestParam String keyword,
            @RequestParam(defaultValue="0") int page,
            @RequestParam(defaultValue="10") int size

    ){

        return productService.search(keyword,page,size);
    }
}