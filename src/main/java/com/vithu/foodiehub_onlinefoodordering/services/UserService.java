package com.vithu.foodiehub_onlinefoodordering.services;

import java.util.List;
import org.springframework.stereotype.Service;
import com.vithu.foodiehub_onlinefoodordering.entity.User;
import com.vithu.foodiehub_onlinefoodordering.reposetory.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User saveUser(User user) {
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
