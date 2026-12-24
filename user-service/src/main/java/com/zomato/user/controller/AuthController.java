
package com.zomato.user.controller;

import com.zomato.user.entity.User;
import com.zomato.user.service.UserService;
import com.zomato.user.dto.LoginRequest;
import com.zomato.user.dto.AuthResponse;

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

    // REGISTER API
    @PostMapping("/register")
    public ResponseEntity<User> registerUser(
            @Valid @RequestBody User user) {

        User registeredUser = userService.registerUser(user);

        registeredUser.setPassword(null);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(registeredUser);
    }

    // LOGIN API
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> loginUser(
            @Valid @RequestBody LoginRequest request) {

        AuthResponse response = userService.loginUser(request);

        return ResponseEntity.ok(response);
    }
}
