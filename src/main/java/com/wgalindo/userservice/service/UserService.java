package com.wgalindo.userservice.service;

import com.wgalindo.userservice.model.User;
import com.wgalindo.userservice.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public List<User> getUsers() throws IOException {
        return repository.findAll();
    }

    public User createUser(User user) throws IOException {
        return repository.save(user);
    }
}