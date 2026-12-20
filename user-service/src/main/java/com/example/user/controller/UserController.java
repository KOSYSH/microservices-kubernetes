package com.example.user.controller;

import com.example.user.model.User;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping({"/api/users", "/users"})
public class UserController {

    private static final Map<Long, User> users = new HashMap<>();
    private static long idCounter = 1;

    @GetMapping
    public List<User> getAllUsers() {
        if ("1.1-broken".equals(System.getenv("LAB_RELEASE"))) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR, "Version de démonstration");
        }
        return new ArrayList<>(users.values());
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        User user = users.get(id);
        if (user == null) {
            throw new RuntimeException("User not found");
        }
        return user;
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        user.setId(idCounter++);
        users.put(user.getId(), user);
        return user;
    }
}
