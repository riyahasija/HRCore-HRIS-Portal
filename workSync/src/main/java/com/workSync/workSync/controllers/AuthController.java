package com.workSync.workSync.controllers;

import com.workSync.workSync.dtos.RegisterRequestDTO;
import com.workSync.workSync.services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins="http://localhost:5173")
public class AuthController {
    @Autowired
    AuthService authService;

    @PostMapping("/register")
    @PreAuthorize("hasRole('HR')")
    public ResponseEntity<Map<String,String>> Register(@RequestBody RegisterRequestDTO user){
        try {
            authService.Register(user);
            return ResponseEntity.ok().body(Map.of("body","Registered Successfully"));
        } catch (Exception e){
            return ResponseEntity.badRequest().body(Map.of("body",e.getMessage()));
        }
    }

    @GetMapping("/health-check")
    public String healthCheck(){
        return "System is up";
    }
}
