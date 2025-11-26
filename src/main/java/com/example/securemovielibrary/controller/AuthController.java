package com.example.securemovielibrary.controller;

import com.example.securemovielibrary.dto.LoginRequestDTO;
import com.example.securemovielibrary.dto.LoginResponseDTO;
import com.example.securemovielibrary.dto.RegisterRequestDTO;
import com.example.securemovielibrary.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // -------------------------------------------------------
    // POST /auth/register → PUBLIC
    // -------------------------------------------------------
    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody RegisterRequestDTO dto) {
        authService.register(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("User registered successfully");
    }

    // -------------------------------------------------------
    // POST /auth/login → PUBLIC
    // Returns JWT token
    // -------------------------------------------------------
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginRequestDTO dto) {
        LoginResponseDTO response = authService.login(dto);
        return ResponseEntity.ok(response);
    }
}
