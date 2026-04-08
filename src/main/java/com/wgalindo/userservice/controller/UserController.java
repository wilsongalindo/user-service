package com.wgalindo.userservice.controller;

import com.wgalindo.userservice.model.User;
import com.wgalindo.userservice.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping
    public List<User> getAllUsers() throws IOException {
        return service.getUsers();
    }

    @PostMapping
    public User createUser(@RequestBody User user) throws IOException {
        return service.createUser(user);
    }
}