package com.aadiandjava.controller;

import com.aadiandjava.model.User;
import com.aadiandjava.service.FeedbackService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final FeedbackService feedbackService;

    public DashboardController(FeedbackService feedbackService) {
        this.feedbackService = feedbackService;
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {

        User user = (User) session.getAttribute("loggedUser");

        if (user == null) {
            return "redirect:/login";
        }

        // get feedback count for logged-in user
        long feedbackCount =
                feedbackService.getFeedbackCount(user.getUsername());

        // send count to UI
        model.addAttribute("feedbackCount", feedbackCount);

        return "dashboard";
    }
}
