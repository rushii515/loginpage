
package com.parenthook.loginmodule.controller;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;

import com.parenthook.loginmodule.DTO.RegisterRequest;
import com.parenthook.loginmodule.DTO.VerifyOtpRequest;
import com.parenthook.loginmodule.entity.User;
import com.parenthook.loginmodule.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Register
    @PostMapping("/register")
    public ResponseEntity<String> registerUser(
            @RequestBody RegisterRequest request) {

        try {
            userService.registerUser(request);
            return ResponseEntity.ok(
                    "User registered successfully!"
            );

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }

    // Send Email OTP
    @PostMapping("/send-email-otp")
    public ResponseEntity<String> sendEmailOtp(
            @RequestParam String email) {

        try {
            String response =
                    userService.generateEmailOtp(email);

            return ResponseEntity.ok(response);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(e.getMessage());

        } catch (Exception e) {
            e.printStackTrace();

            return ResponseEntity.internalServerError()
                    .body("Email sending failed: " + e.getMessage());
        }
    }

    
@PostMapping("/verify-email-otp")
public ResponseEntity<String> verifyEmailOtp(
        @RequestBody VerifyOtpRequest request,
        HttpServletRequest httpRequest) {

    User user = userService.verifyEmailOtp(
            request.getEmail().trim(),
            request.getOtp().trim()
    );

    if (user == null) {
        return ResponseEntity.badRequest()
                .body("Invalid or expired OTP!");
    }

    UsernamePasswordAuthenticationToken authentication =
            new UsernamePasswordAuthenticationToken(
                    user.getEmail(),
                    null,
                    List.of(new SimpleGrantedAuthority("ROLE_USER"))
            );

    SecurityContext context =
            SecurityContextHolder.createEmptyContext();

    context.setAuthentication(authentication);

    SecurityContextHolder.setContext(context);

    httpRequest.getSession(true).setAttribute(
            HttpSessionSecurityContextRepository
                    .SPRING_SECURITY_CONTEXT_KEY,
            context
    );

    return ResponseEntity.ok("Login successful!");
}


    // Dashboard


@GetMapping("/dashboard")
public ResponseEntity<?> dashboard() {

    var authentication =
            SecurityContextHolder.getContext().getAuthentication();

    if (authentication == null ||
            !authentication.isAuthenticated() ||
            authentication instanceof
            org.springframework.security.authentication.AnonymousAuthenticationToken) {

        return ResponseEntity.status(401)
                .body("Please login first!");
    }

    return ResponseEntity.ok(
            java.util.Map.of(
                    "email", authentication.getName(),
                    "status", "Logged In",
                    "message", "Welcome to Dashboard!"
            )
    );
}


    // Logout
    @PostMapping("/logout")
    public ResponseEntity<String> logout(
            HttpServletRequest request) {

        var session = request.getSession(false);

        if (session != null) {
            session.invalidate();
        }

        SecurityContextHolder.clearContext();

        return ResponseEntity.ok("Logout successful!");
    }
}
