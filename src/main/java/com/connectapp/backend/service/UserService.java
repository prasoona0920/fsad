package com.connectapp.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.connectapp.backend.dto.UserResponse;
import com.connectapp.backend.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(UserResponse::from)
                .toList();
    }
}
