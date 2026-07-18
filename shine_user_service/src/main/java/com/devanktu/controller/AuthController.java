package com.devanktu.controller;

import com.devanktu.domain.AuthResponse;
import com.devanktu.domain.LoginDto;
import com.devanktu.domain.SignupDto;
import com.devanktu.service.AuthService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping(value = "/signup", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<AuthResponse> signup(@RequestBody SignupDto signupDto) throws Exception {
        AuthResponse response = this.authService.signup(signupDto);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginDto loginDto) throws Exception {
        AuthResponse response = this.authService.login(loginDto.getEmail(), loginDto.getPassword());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/access-token/refresh-token/{refreshToken}")
    public ResponseEntity<AuthResponse> getAccessToken(@PathVariable String refreshToken) throws Exception {
        AuthResponse response = this.authService.getAccessTokenFromRefreshToken(refreshToken);
        return ResponseEntity.ok(response);
    }

}
