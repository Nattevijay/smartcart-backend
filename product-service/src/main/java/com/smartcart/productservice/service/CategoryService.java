package com.smartcart.productservice.service;

import com.smartcart.productservice.dtos.CategoryRequest;
import com.smartcart.productservice.entity.Category;
import com.smartcart.productservice.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public Category create(CategoryRequest request){

        Category category = Category.builder()
                .name(request.getName())
                .build();

        return categoryRepository.save(category);
    }

    public List<Category> getAll(){

        return categoryRepository.findAll();
    }
}