package com.vithu.foodiehub_onlinefoodordering.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;
import com.vithu.foodiehub_onlinefoodordering.entity.User;
import com.vithu.foodiehub_onlinefoodordering.services.UserService;

@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        User savedUser = userService.saveUser(user);
        return savedUser;
    }

    @GetMapping
    public List<User> getUsers() {
        return userService.getAllUsers();
    }
}
