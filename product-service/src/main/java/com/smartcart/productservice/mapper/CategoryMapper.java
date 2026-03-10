package com.smartcart.productservice.mapper;

import com.smartcart.productservice.dtos.CategoryResponse;
import com.smartcart.productservice.entity.Category;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    CategoryResponse toDto(Category category);
}
