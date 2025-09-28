package com.example.demo;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for business logic endpoints.
 * You can add more endpoints here as your app grows.
 */
@RestController
public class HelloController {

    /**
     * Handles GET requests to /greet.
     * This is where you can add business logic, e.g., personalized greetings.
     * @return a greeting message
     */
    @CrossOrigin(origins = "http://localhost:3000") // Allow frontend to access this endpoint
    @GetMapping("/greet")
    public String greet() {
        // Business logic can go here
        return "Hello, Spring Boot learner!";
    }
}
