package com.zorvyn.assessment.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.zorvyn.assessment.entity.Role;
import com.zorvyn.assessment.entity.User;
import com.zorvyn.assessment.repository.UserRepository;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserRepository repo;

    // 👤 Get all users (ADMIN only)
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<User> getAllUsers() {
        return repo.findAll();
    }

    // 🔄 Update user role
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/role")
    public User updateRole(@PathVariable Long id, @RequestParam String role) {
        User user = repo.findById(id).orElseThrow();
        user.setRole(Role.valueOf("ROLE_" + role.toUpperCase()));
        return repo.save(user);
    }

    // 🚫 Activate / Deactivate user
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/status")
    public User updateStatus(@PathVariable Long id, @RequestParam boolean active) {
        User user = repo.findById(id).orElseThrow();
        user.setActive(active);
        return repo.save(user);
    }
}