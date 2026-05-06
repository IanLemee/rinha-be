package com.ian.rinha_backend_java_ann.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthCheckController {

    @GetMapping("/ready")
    public ResponseEntity<Void> healthCheck() {
        return ResponseEntity.ok().build();
    }
}
