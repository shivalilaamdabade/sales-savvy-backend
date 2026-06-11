package com.salessavy.config;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class RootController {

    @GetMapping
    public ResponseEntity<String> home() {
        return ResponseEntity.ok("Sales Savvy backend is running. Use /api endpoints from the frontend.");
    }
}
