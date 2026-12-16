
package com.parenthook.loginmodule.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.parenthook.loginmodule.entity.User;
import com.parenthook.loginmodule.service.UserService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Send Email OTP
    @PostMapping("/send-email-otp")
    public ResponseEntity<String> sendEmailOtp(
            @RequestParam String email) {

        String response = userService.generateEmailOtp(email);

        return ResponseEntity.ok(response);
    }

    // Register User
    @PostMapping("/register")
    public ResponseEntity<String> registerUser(
            @RequestBody User user) {

        userService.saveUser(user);

        return ResponseEntity.ok(
                "User registered successfully!"
        );
    }
}
