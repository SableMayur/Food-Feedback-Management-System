package com.aadiandjava.model;


import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
public class Feedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Breakfast / Lunch / Dinner
    private String mealType;

    // Rating from 1 to 5
    private int rating;

    // User feedback comment
    private String comment;

    // Date of feedback
    private LocalDateTime createdAt;

    // Username of logged-in user
    private String username;
}
