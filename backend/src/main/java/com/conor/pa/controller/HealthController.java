package com.conor.pa.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.Map;
import org.springframework.web.bind.annotation.RequestParam;



@RestController 
public class HealthController {
    @GetMapping("/api/health")
    public Map<String, String> health(){
        return Map.of(
            "status", "running",
            "application", "PA"
        );
    }
}
