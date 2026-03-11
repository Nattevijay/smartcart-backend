package com.smartcart.userservice.service;

import com.smartcart.userservice.dtos.UserResponse;
import com.smartcart.userservice.mapper.UserMapper;
import com.smartcart.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public Page<UserResponse> getUsers(int page, int size, String sort){

        Pageable pageable =
                PageRequest.of(page,size, Sort.by(sort));

        return userRepository.findAll(pageable)
                .map(user -> UserResponse.builder()
                        .id(user.getId())
                        .name(user.getName())
                        .email(user.getEmail())
                        .build());
    }
}
