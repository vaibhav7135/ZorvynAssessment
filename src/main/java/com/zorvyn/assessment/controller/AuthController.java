package com.zorvyn.assessment.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zorvyn.assessment.dto.AuthRequest;
import com.zorvyn.assessment.dto.RegisterRequest;
import com.zorvyn.assessment.entity.Role;
import com.zorvyn.assessment.entity.User;
import com.zorvyn.assessment.repository.UserRepository;
import com.zorvyn.assessment.security.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // 🔐 LOGIN
    @PostMapping("/login")
    public String login(@RequestBody AuthRequest request) {

        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        if (auth.isAuthenticated()) {
            return jwtUtil.generateToken(request.getEmail());
        } else {
            throw new RuntimeException("Invalid credentials");
        }
    }

    // 👤 REGISTER
    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {

        // check if user exists
        if (userRepo.findByEmail(request.getEmail()).isPresent()) {
            return "User already exists!";
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());

        // 🔥 IMPORTANT: encode password
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        user.setRole(Role.valueOf("ROLE_" + request.getRole().toUpperCase()));
        user.setActive(true);

        userRepo.save(user);

        return "User registered successfully!";
    }
}