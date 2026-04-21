package com.faraz.SpringAIChatBot.controller;

import com.faraz.SpringAIChatBot.dto.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        // TODO: Implement login logic
        // Validate request, check user existence, send OTP, etc.

        // Mock response for now - adjust based on method
        String method = request.getMethod();
        String value = request.getValue();
        String maskedValue;
        String message;
        String otpSentTo;

        if ("email".equals(method)) {
            // Mask email: e.g., ah***@example.com
            int atIndex = value.indexOf('@');
            if (atIndex > 0) {
                String localPart = value.substring(0, atIndex);
                String domain = value.substring(atIndex);
                if (localPart.length() > 2) {
                    maskedValue = localPart.substring(0, 2) + "***" + domain;
                } else {
                    maskedValue = "***" + domain;
                }
            } else {
                maskedValue = "***";
            }
            message = "OTP sent successfully to your email";
            otpSentTo = "email";
        } else if ("phone".equals(method)) {
            // Mask phone: e.g., 0312-***4567
            if (value.length() > 6) {
                maskedValue = value.substring(0, 4) + "-***" + value.substring(value.length() - 4);
            } else {
                maskedValue = "***";
            }
            message = "OTP sent successfully to your phone";
            otpSentTo = "phone";
        } else {
            // Default to email
            maskedValue = "***";
            message = "OTP sent successfully";
            otpSentTo = "email";
        }

        LoginResponse response = new LoginResponse(
            true,
            message,
            "SESSION_" + java.util.UUID.randomUUID().toString().replace("-", "").substring(0, 15),
            maskedValue,
            otpSentTo,
            900,
            5
        );
        return ResponseEntity.ok(response);
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<VerifyOtpResponse> verifyOtp(@RequestBody VerifyOtpRequest request) {
        // TODO: Implement OTP verification logic
        // Validate session, check OTP, generate tokens, etc.

        // Mock response for now
        VerifyOtpResponse.User user = new VerifyOtpResponse.User(
            "USER001",
            "Ahmed Raza",
            "ahmed@example.com",
            "0312-1234567"
        );
        VerifyOtpResponse response = new VerifyOtpResponse(
            true,
            "Login successful",
            "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
            "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
            3600,
            604800,
            user
        );
        return ResponseEntity.ok(response);
    }

    @PostMapping("/resend-otp")
    public ResponseEntity<Void> resendOtp(@RequestBody ResendOtpRequest request) {
        // TODO: Implement resend OTP logic
        // Validate session, resend OTP, etc.

        // Mock response for now
        return ResponseEntity.ok().build();
    }

    @PostMapping("/refresh-token")
    public ResponseEntity<TokenResponse> refreshToken(@RequestBody RefreshTokenRequest request) {
        // TODO: Implement token refresh logic
        // Validate refresh token, generate new access token, etc.

        // Mock response for now
        TokenResponse response = new TokenResponse(
            true,
            "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
            3600
        );
        return ResponseEntity.ok(response);
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@RequestHeader("Authorization") String authorization) {
        // TODO: Implement logout logic
        // Extract token from Authorization header, invalidate session/tokens, etc.

        // Mock response for now
        return ResponseEntity.ok().build();
    }

    @GetMapping("/validate-token")
    public ResponseEntity<TokenValidationResponse> validateToken(@RequestHeader("Authorization") String authorization) {
        // TODO: Implement token validation logic
        // Extract token from Authorization header, validate it, etc.

        // Mock response for now
        TokenValidationResponse response = new TokenValidationResponse(
            true,
            "USER001",
            java.time.ZonedDateTime.now().plusHours(1)
        );
        return ResponseEntity.ok(response);
    }
}