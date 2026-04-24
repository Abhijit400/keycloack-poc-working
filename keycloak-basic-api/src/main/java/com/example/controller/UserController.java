package com.example.controller;

import com.example.dto.CreateUserRequest;
import com.example.entity.AppUser;
import com.example.service.UserService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public AppUser createUser(@RequestBody CreateUserRequest req) {
        return service.createUser(req);
    }
}