package com.example.Complaint_Management.config;

import com.example.Complaint_Management.entity.User;
import com.example.Complaint_Management.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserService userService;

    @Override
    public void run(String... args) throws Exception {
        // Create default admin user if not exists
        if (userService.findByUsername("admin").isEmpty()) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword("admin123");
            admin.setEmail("admin@example.com");
            admin.setFullName("System Administrator");
            admin.setRole(User.Role.ADMIN);
            userService.saveUser(admin);
        }
    }
}