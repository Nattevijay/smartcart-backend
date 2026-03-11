package com.smartcart.userservice.mapper;

import com.smartcart.userservice.dtos.UserResponse;
import com.smartcart.userservice.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponse toDto(User user);
}
