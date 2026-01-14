package com.aadiandjava.service;

import org.springframework.stereotype.Service;

import com.aadiandjava.model.User;
import com.aadiandjava.repo.UserRepository;


@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    // register user
    public void registerUser(User user) {
        repo.save(user);
    }

    // login logic (NO security)
    public User login(String username, String password) {

        User user = repo.findByUsername(username);

        // check username & password
        if (user != null && user.getPassword().equals(password)) {
            return user; // success
        }
        return null; // fail
    }
}