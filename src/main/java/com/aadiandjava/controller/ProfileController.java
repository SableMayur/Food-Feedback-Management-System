package com.aadiandjava.controller;

import com.aadiandjava.model.User;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProfileController {

    // Show profile page
    @GetMapping("/profile")
    public String profile(HttpSession session, Model model) {

        // get logged-in user from session
        User user = (User) session.getAttribute("loggedUser");

        // if user not logged in → redirect to login
        if (user == null) {
            return "redirect:/login";
        }

        // send user data to UI
        model.addAttribute("user", user);

        // load profile.html
        return "profile";
    }
}
