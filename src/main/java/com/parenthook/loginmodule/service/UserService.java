
package com.parenthook.loginmodule.service;

import java.security.SecureRandom;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.parenthook.loginmodule.entity.User;
import com.parenthook.loginmodule.repository.UserRepository;
import com.parenthook.loginmodule.DTO.RegisterRequest;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final EmailService emailService;

    private final SecureRandom random = new SecureRandom();

    public UserService(
            UserRepository userRepository,
            EmailService emailService) {

        this.userRepository = userRepository;
        this.emailService = emailService;
    }

    // Register User
    public User registerUser(RegisterRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new IllegalArgumentException(
                    "Email already registered!"
            );
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setMobileNumber(request.getMobileNumber());

        return userRepository.save(user);
    }

    // Generate and Send Email OTP
    public String generateEmailOtp(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "User not found! Please register first."
                        ));

        String otp = String.format(
                "%06d",
                random.nextInt(1000000)
        );

        user.setOtp(otp);
        user.setOtpExpiry(
                LocalDateTime.now().plusMinutes(5)
        );

        userRepository.save(user);

        emailService.sendOtp(email, otp);

        return "OTP sent successfully to your email!";
    }

    // Verify Email OTP
    public User verifyEmailOtp(String email, String otp) {

        User user = userRepository.findByEmail(email)
                .orElse(null);

        if (user == null) {
            return null;
        }

        if (user.getOtp() == null ||
                !user.getOtp().equals(otp)) {
            return null;
        }

        if (user.getOtpExpiry() == null ||
                !user.getOtpExpiry().isAfter(LocalDateTime.now())) {
            return null;
        }

        // Clear OTP after successful verification
        user.setOtp(null);
        user.setOtpExpiry(null);

        return userRepository.save(user);
    }
}
