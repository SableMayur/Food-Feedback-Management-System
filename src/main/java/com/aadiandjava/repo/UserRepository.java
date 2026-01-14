package com.aadiandjava.repo;


import org.springframework.data.jpa.repository.JpaRepository;

import com.aadiandjava.model.User;


// Handles DB operations for User
public interface UserRepository extends JpaRepository<User, Long> {

	   // find user by username (used in login)
    User findByUsername(String username);
}

