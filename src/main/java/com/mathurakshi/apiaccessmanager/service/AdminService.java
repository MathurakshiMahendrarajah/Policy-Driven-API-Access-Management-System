package com.mathurakshi.apiaccessmanager.service;

import com.mathurakshi.apiaccessmanager.entity.User;
import com.mathurakshi.apiaccessmanager.repository.UserRepository;
import com.mathurakshi.apiaccessmanager.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;


import java.util.Optional;

@Service
public class AdminService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    // Login admin and return JWT
    public String login(String username, String password) throws Exception {
        Optional<User> optionalUser = userRepository.findByUsername(username);

        if (optionalUser.isEmpty()) {
            throw new Exception("User not found");
        }

        User user = optionalUser.get();

        if (!user.getRole().equals("ADMIN")) {
            throw new Exception("Not an admin user");
        }

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new Exception("Invalid password");
        }

        // Generate JWT
        return jwtUtil.generateToken(username);
    }
}