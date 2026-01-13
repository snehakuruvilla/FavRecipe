package com.abnamro.recipe.api;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/health")
public class HealthController {
    @GetMapping
    public Map<String, String> status() {
        return Map.of("status", "UP", "timestamp", java.time.Instant.now().toString());
    }
}

