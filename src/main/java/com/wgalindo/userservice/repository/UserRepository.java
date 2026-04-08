package com.wgalindo.userservice.repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.wgalindo.userservice.model.User;
import org.springframework.stereotype.Repository;

import java.io.File;
import java.io.IOException;
import java.util.*;

@Repository
public class UserRepository {

    private final ObjectMapper mapper = new ObjectMapper();
    private final String FILE_PATH = "src/main/resources/data/users.json";

    public List<User> findAll() throws IOException {
        File file = new File(FILE_PATH);
        return Arrays.asList(mapper.readValue(file, User[].class));
    }

    public User save(User user) throws IOException {
        File file = new File(FILE_PATH);

        List<User> users = new ArrayList<>();

        if (file.exists()) {
            users = new ArrayList<>(Arrays.asList(mapper.readValue(file, User[].class)));
        }

        user.setId(generateId(users));
        users.add(user);

        mapper.writeValue(file, users);

        return user;
    }

    private int generateId(List<User> users) {
        return users.stream()
                .mapToInt(User::getId)
                .max()
                .orElse(0) + 1;
    }
}