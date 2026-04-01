package com.finance.finance_backend.controller;

import com.finance.finance_backend.model.User;
import com.finance.finance_backend.repository.UserRepository;
import com.finance.finance_backend.response.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserRepository userRepository;

    // Constructor Injection
    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Create User
    @PostMapping
    public ApiResponse<User> createUser(@RequestBody User user) {
        User savedUser = userRepository.save(user);
        return new ApiResponse<>("success", savedUser);
    }

    // Get All Users
    @GetMapping
    public ApiResponse<List<User>> getAllUsers() {
        List<User> users = userRepository.findAll();
        return new ApiResponse<>("success", users);
    }
}