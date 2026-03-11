package com.smartcart.userservice.service;

import com.smartcart.userservice.config.JwtService;
import com.smartcart.userservice.dtos.AuthResponse;
import com.smartcart.userservice.dtos.LoginRequest;
import com.smartcart.userservice.dtos.RegisterRequest;
import com.smartcart.userservice.entity.Role;
import com.smartcart.userservice.entity.User;
import com.smartcart.userservice.event.UserCreatedEvent;
import com.smartcart.userservice.repository.RoleRepository;
import com.smartcart.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    @Value("${rabbit.activity.exchange}")
    private String activityExchange;
    @Value("${rabbit.activity.routingKey}")
    private String activityRoutingKey;

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final RabbitTemplate rabbitTemplate;

    public AuthResponse register(RegisterRequest registerRequest) {



        if (userRepository.existsByEmail(registerRequest.getEmail())) {
            throw new RuntimeException("Email Already Exists");
        }

//        Role role = roleRepository.findByName("ROLE_USER").orElseThrow();
        Role role = roleRepository.findByName("ROLE_USER")
                .orElseGet(() -> roleRepository.save(
                        Role.builder()
                                .name("ROLE_USER")
                                .build()
                ));
        User user = User.builder()
                .name(registerRequest.getName())
                .email(registerRequest.getEmail())
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .roles(Set.of(role))
                .build();


        userRepository.save(user);

        rabbitTemplate.convertAndSend(activityExchange,
                activityRoutingKey,
                new UserCreatedEvent(user.getId(), user.getEmail())
        );

        log.info("User created {}", user.getEmail());

        String token = jwtService.generateToken(user.getEmail());

        return AuthResponse.builder()
                .email(user.getEmail())
                .token(token)
                .build();
    }

    public AuthResponse login(LoginRequest loginRequest) {
        User user = userRepository.findByEmail(loginRequest.getEmail()).orElseThrow();

        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtService.generateToken(user.getEmail());

        return AuthResponse.builder()
                .email(user.getEmail())
                .token(token)
                .build();
    }
}
