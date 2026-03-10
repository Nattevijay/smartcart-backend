package com.smartcart.userservice.dtos;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthResponse {

    private String email;
    private String token;
}
