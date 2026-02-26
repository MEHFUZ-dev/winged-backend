package com.example.portfolio.controller;

import com.example.portfolio.entity.User;      // ✅ Correct import
import com.example.portfolio.repository.UserRepository;
import com.example.portfolio.service.CustomUserDetailsService;
import com.example.portfolio.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@RestController
//@RequestMapping("/users")
public class UserController {

    private final UserRepository userRepository;
    private final UserService userService;
    private final CustomUserDetailsService customUserDetailsService;
//    private final UserService userService;

    public UserController(UserRepository userRepository, UserService userService, CustomUserDetailsService customUserDetailsService){
        this.userRepository = userRepository;
        this.userService = userService;
        this.customUserDetailsService = customUserDetailsService;
    }

    @PostMapping("/register")
    public User register(@RequestBody User user){
        return userService.register(user);
    }


    @PostMapping("/login")
    public String login(@RequestBody User user){
        return userService.verify(user);

    }


}


