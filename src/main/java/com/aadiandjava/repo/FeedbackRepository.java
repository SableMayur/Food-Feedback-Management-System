package com.aadiandjava.repo;


import org.springframework.data.jpa.repository.JpaRepository;

import com.aadiandjava.model.Feedback;

import java.util.List;

// DB operations for Feedback
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {

    // get all feedback by user
    List<Feedback> findByUsername(String username);
    
 // fetch all feedback (admin use)
    List<Feedback> findAll();
    
    // count feedback given by a specific user
    long countByUsername(String username);
}