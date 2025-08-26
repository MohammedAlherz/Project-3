package com.example.bankmanagementsystem.Controller;

import com.example.bankmanagementsystem.Service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    @GetMapping("/users")
    public ResponseEntity<?> getAllUsers() {
        return ResponseEntity.status(200).body(authService.getAllUsers());
    }

    @GetMapping("/users/role/{role}")
    public ResponseEntity<?> getAllUsersByRole(@PathVariable String role) {
        return ResponseEntity.status(200).body(authService.getAllUserByRole(role));
    }

}
