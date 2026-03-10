package com.smartcart.productservice.controller;

import com.smartcart.productservice.dtos.CategoryRequest;
import com.smartcart.productservice.entity.Category;
import com.smartcart.productservice.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping
    public Category create(
            @RequestBody CategoryRequest request){

        return categoryService.create(request);
    }

    @GetMapping
    public List<Category> getAll(){

        return categoryService.getAll();
    }
}
