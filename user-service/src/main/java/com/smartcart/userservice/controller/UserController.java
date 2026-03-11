package com.smartcart.userservice.controller;

import com.smartcart.userservice.dtos.UserResponse;
import com.smartcart.userservice.entity.User;
import com.smartcart.userservice.repository.UserRepository;
import com.smartcart.userservice.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;
    private final UserService userService;

    @GetMapping("/all")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {

        return userRepository.findById(id).orElseThrow();
    }

    @GetMapping
    public Page<UserResponse> getUsers(

            @RequestParam(defaultValue="0") int page,
            @RequestParam(defaultValue="10") int size,
            @RequestParam(defaultValue="id") String sort

    ){
        return userService.getUsers(page,size,sort);
    }
}
