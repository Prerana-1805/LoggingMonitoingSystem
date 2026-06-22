package com.example.loggingdemo.controller;

import com.example.loggingdemo.exception.ResourceNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @GetMapping("/{id}")
    public Map<String, String> getUserById(@PathVariable String id) {
        
        // Test Case 1: Success Path
        if ("admin".equalsIgnoreCase(id)) {
            Map<String, String> user = new HashMap<>();
            user.put("id", "admin");
            user.put("name", "System Administrator");
            user.put("email", "admin@example.com");
            return user;
        }
        
        // Test Case 2: Critical Server Crash Path (500 Error)
        if ("error".equalsIgnoreCase(id)) {
            throw new RuntimeException("Simulated critical database server failure!");
        }

        // Test Case 3: Handled Exception Path (404 Error)
        // Any other input (like 'unknown') will trigger this custom exception
        throw new ResourceNotFoundException("User with ID '" + id + "' does not exist in the system.");
    }
}