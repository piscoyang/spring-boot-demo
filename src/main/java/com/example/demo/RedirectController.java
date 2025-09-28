package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controller to redirect root requests to the React frontend.
 */
@Controller
public class RedirectController {
    @GetMapping("/")
    public String redirectToFrontend() {
        // Redirect to the React frontend running on port 3000
        return "redirect:http://localhost:3000/";
    }
}

