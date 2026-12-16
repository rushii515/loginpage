
package com.parenthook.loginmodule.service;

import java.security.SecureRandom;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.parenthook.loginmodule.entity.User;
import com.parenthook.loginmodule.repository.UserRepository;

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

    public User saveUser(User user) {
        return userRepository.save(user);
    }

    // Generate and Send Email OTP
    public String generateEmailOtp(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found!")
                );

        int number = random.nextInt(1000000);
        String otp = String.format("%06d", number);

        user.setOtp(otp);
        user.setOtpExpiry(LocalDateTime.now().plusMinutes(5));

        userRepository.save(user);

        emailService.sendOtp(email, otp);

        return "OTP sent successfully to your email!";
    }
}
