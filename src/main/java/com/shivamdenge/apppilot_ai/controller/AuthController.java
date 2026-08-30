package com.shivamdenge.apppilot_ai.controller;

import com.shivamdenge.apppilot_ai.dto.auth.AuthResponseDTO;
import com.shivamdenge.apppilot_ai.dto.auth.LoginRequestDTO;
import com.shivamdenge.apppilot_ai.dto.auth.SignupRequestDTO;
import com.shivamdenge.apppilot_ai.dto.auth.UserProfileResponseDTO;
import com.shivamdenge.apppilot_ai.service.AuthService;
import com.shivamdenge.apppilot_ai.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private AuthService authService;
    private UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponseDTO> signup(SignupRequestDTO request) {
        return ResponseEntity.ok(authService.signup(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(LoginRequestDTO request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @GetMapping("/me")
    public ResponseEntity<UserProfileResponseDTO> getProfile() {
        Long userId = 1L;
        return ResponseEntity.ok(userService.getProfile(userId));
    }

}