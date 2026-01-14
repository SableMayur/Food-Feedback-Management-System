package com.aadiandjava.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.aadiandjava.model.User;
import com.aadiandjava.service.UserService;

@Controller
public class RegisterController {

    private final UserService service;

    public RegisterController(UserService service) {
        this.service = service;
    }

    // Show register page
    @GetMapping("/register")
    public String registerPage() {
        return "register";   // shows register.html
    }

    // Handle form submit
    @PostMapping("/register")
    public String register(User user) {

        // Save user in database
        service.registerUser(user);

        // After register → go to login
        return "redirect:/login";
    }
}
