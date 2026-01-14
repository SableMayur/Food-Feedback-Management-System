package com.aadiandjava.controller;


import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.aadiandjava.model.Feedback;
import com.aadiandjava.model.User;
import com.aadiandjava.service.FeedbackService;

@Controller
public class FeedbackController {

    private final FeedbackService service;

    public FeedbackController(FeedbackService service) {
        this.service = service;
    }

    // Show feedback form
    @GetMapping("/feedback")
    public String feedbackPage(HttpSession session) {

        // check login
        User user = (User) session.getAttribute("loggedUser");
        if (user == null) {
            return "redirect:/login";
        }

        return "feedback";
    }

    // Handle feedback submit
    @PostMapping("/feedback")
    public String submitFeedback(
            Feedback feedback,
            HttpSession session
    ) {

        User user = (User) session.getAttribute("loggedUser");
        if (user == null) {
            return "redirect:/login";
        }

        // attach username to feedback
        feedback.setUsername(user.getUsername());

        service.saveFeedback(feedback);

        return "redirect:/dashboard";
    }
}

