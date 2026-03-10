package com.smartcart.productservice.mapper;

import com.smartcart.productservice.dtos.ProductResponse;
import com.smartcart.productservice.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    @Mapping(source = "category.name", target = "category")
    ProductResponse toDto(Product product);
}
