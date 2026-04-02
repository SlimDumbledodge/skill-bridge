package com.skillbridge.controller;

import com.skillbridge.entity.User;
import com.skillbridge.service.UserService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private final UserService userService;
    private final BCryptPasswordEncoder bcryptEncoder;

    public UserController(UserService userService, BCryptPasswordEncoder bcryptEncoder) {
        this.userService = userService;
        this.bcryptEncoder = bcryptEncoder;
    }

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        user.setPassword(bcryptEncoder.encode(user.getPassword()));
        return userService.register(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {
        return userService.verifyUser(user);
    }
}
