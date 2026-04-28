package com.connectapp.backend.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.connectapp.backend.dto.AuthRequest;
import com.connectapp.backend.dto.SignupRequest;
import com.connectapp.backend.dto.UserResponse;
import com.connectapp.backend.exception.ApiException;
import com.connectapp.backend.model.User;
import com.connectapp.backend.repository.UserRepository;

@Service
public class AuthService {

    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse signup(SignupRequest request) {
        String normalizedEmail = normalize(request.getEmail());

        if (userRepository.findByEmail(normalizedEmail).isPresent()) {
            throw new ApiException(HttpStatus.CONFLICT, "User already exists with this email");
        }

        User user = new User();
        user.setName(request.getName().trim());
        user.setEmail(normalizedEmail);
        user.setPassword(request.getPassword());
        user.setRole(request.getRole());

        return UserResponse.from(userRepository.save(user));
    }

    public UserResponse login(AuthRequest request) {
        User user = userRepository.findByEmail(normalize(request.getEmail()))
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "User not found"));

        if (!user.getPassword().equals(request.getPassword())) {
            throw new ApiException(HttpStatus.UNAUTHORIZED, "Invalid password");
        }

        if (user.getRole() != request.getRole()) {
            throw new ApiException(HttpStatus.UNAUTHORIZED, "Selected role does not match this account");
        }

        return UserResponse.from(user);
    }

    private String normalize(String value) {
        return value == null ? null : value.trim().toLowerCase();
    }
}
