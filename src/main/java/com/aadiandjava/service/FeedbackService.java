package com.aadiandjava.service;


import org.springframework.stereotype.Service;

import com.aadiandjava.model.Feedback;
import com.aadiandjava.repo.FeedbackRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class FeedbackService {

    private final FeedbackRepository repo;

    public FeedbackService(FeedbackRepository repo) {
        this.repo = repo;
    }

    // Save feedback
    public void saveFeedback(Feedback feedback) {

        // set current date automatically
    	feedback.setCreatedAt(LocalDateTime.now());

        repo.save(feedback);
    }
    
    public List<Feedback> getAllFeedback() {
        return repo.findAll();
    }

    
 // get feedback count for user
    public long getFeedbackCount(String username) {
        return repo.countByUsername(username);
    }
}
