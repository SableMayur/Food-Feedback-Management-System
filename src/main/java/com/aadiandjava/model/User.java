package com.aadiandjava.model;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class User {

    // Primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // username entered by user
    private String username;

    // password entered by user (plain for now)
    private String password;

    // STUDENT or ADMIN
    private String role;
}
