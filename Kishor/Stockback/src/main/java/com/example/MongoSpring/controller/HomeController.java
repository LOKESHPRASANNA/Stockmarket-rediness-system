package com.example.MongoSpring.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.HashMap;
import java.util.Map;

@RestController
public class HomeController {

    @GetMapping("/")
    public Map<String, Object> home() {
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Stock Market API Server is running!");
        response.put("status", "OK");
        response.put("version", "1.0.0");

        Map<String, String> endpoints = new HashMap<>();
        endpoints.put("Users API", "/api/users");
        endpoints.put("Stocks API", "/api/stocks");
        endpoints.put("Budgets API", "/api/budgets");
        endpoints.put("Expenses API", "/api/expenses");
        endpoints.put("Portfolio API", "/api/portfolio");

        response.put("availableEndpoints", endpoints);

        return response;
    }
}