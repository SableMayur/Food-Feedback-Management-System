package com.aadiandjava.controller;


import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.aadiandjava.model.User;
import com.aadiandjava.service.FeedbackService;

@Controller
public class AdminController {

    private final FeedbackService service;

    public AdminController(FeedbackService service) {
        this.service = service;
    }

    @GetMapping("/admin")
    public String adminDashboard(HttpSession session, Model model) {

        // check login
        User user = (User) session.getAttribute("loggedUser");
        if (user == null) {
            return "redirect:/login";
        }

        // check admin role
        if (!"ADMIN".equals(user.getRole())) {
            return "redirect:/dashboard";
        }

        // send feedback list to UI
        model.addAttribute("feedbacks", service.getAllFeedback());

        return "admin";
    }
}
