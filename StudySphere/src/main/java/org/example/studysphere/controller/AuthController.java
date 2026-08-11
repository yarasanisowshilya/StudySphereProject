package org.example.studysphere.controller;


import org.example.studysphere.dto.request.ForgotPasswordRequest;
import org.example.studysphere.dto.request.LoginRequest;
import org.example.studysphere.dto.request.RegisterRequest;
import org.example.studysphere.dto.request.ResetPasswordRequest;
import org.example.studysphere.dto.response.LoginResponse;
import org.example.studysphere.dto.response.UserResponse;
import org.example.studysphere.service.interfaces.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse register(@Valid @RequestBody RegisterRequest request) {
        System.out.println("====== REGISTER API HIT ======");

        return userService.register(request);
    }

    @PostMapping("/login")
    public LoginResponse login(
            @Valid @RequestBody LoginRequest request) {

        return userService.login(request);
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<String> forgotPassword(
            @Valid @RequestBody ForgotPasswordRequest request) {

        userService.forgotPassword(request);

        return ResponseEntity.ok("Password reset link sent successfully.");
    }

    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(
            @Valid @RequestBody ResetPasswordRequest request) {

        userService.resetPassword(request);

        return ResponseEntity.ok("Password updated successfully.");

    }
}