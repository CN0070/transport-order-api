package com.company.transport.controller;

import com.company.transport.dto.LoginRequest;
import com.company.transport.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest request) {
        if ("admin".equals(request.getUsername()) && "admin".equals(request.getPassword())) {
            return ResponseEntity.ok(jwtUtil.generateToken(request.getUsername()));
        }
        return ResponseEntity.status(401).body("Credenciales inválidas");
    }
}
