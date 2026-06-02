package com.example.b5.controller;

import com.example.b5.jwt.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/public")
@RequiredArgsConstructor
public class AuthController {

    private final JwtTokenProvider tokenProvider;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> request) {
        String username = request.get("username");
        String password = request.get("password");

        if (("player".equals(username) || "mod".equals(username) || "admin".equals(username)) && "123".equals(password)) {
            java.util.Date now = new java.util.Date();
            String token = io.jsonwebtoken.Jwts.builder()
                    .subject(username)
                    .issuedAt(now)
                    .expiration(new java.util.Date(now.getTime() + 3600000))
                    .signWith(io.jsonwebtoken.security.Keys.secretKeyFor(io.jsonwebtoken.SignatureAlgorithm.HS256))
                    .compact();
            return ResponseEntity.ok(Map.of("accessToken", token));
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Sai mật khẩu!");
    }
}