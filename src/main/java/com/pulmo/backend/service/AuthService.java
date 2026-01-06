package com.pulmo.backend.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pulmo.backend.entity.User;
import com.pulmo.backend.repository.UserRepository;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    public String login(String email, String password) {

        Optional<User> userOptional = userRepository.findByEmail(email);

        if (userOptional.isEmpty()) {
            return "USER_NOT_FOUND";
        }

        User user = userOptional.get();

        if (!user.getPassword().equals(password)) {
            return "INVALID_PASSWORD";
        }

        return "LOGIN_SUCCESS";
    }
}
