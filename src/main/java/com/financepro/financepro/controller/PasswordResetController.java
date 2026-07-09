package com.financepro.financepro.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.financepro.financepro.dto.ForgotPasswordRequest;
import com.financepro.financepro.dto.ResetPasswordRequest;
import com.financepro.financepro.dto.VerifyOtpRequest;
import com.financepro.financepro.service.PasswordResetService;

@RestController
@RequestMapping("/auth/forgot-password")
public class PasswordResetController {

    @Autowired
    private PasswordResetService passwordResetService;

    @PostMapping("/send-otp")
    public ResponseEntity<String> sendOtp(
            @RequestBody ForgotPasswordRequest request) {

        passwordResetService.sendOtp(request);

        return ResponseEntity.ok(
                "OTP sent successfully.");
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<String> verifyOtp(
            @RequestBody VerifyOtpRequest request) {

        passwordResetService.verifyOtp(request);

        return ResponseEntity.ok(
                "OTP verified successfully.");
    }

    @PostMapping("/reset")
    public ResponseEntity<String> resetPassword(
            @RequestBody ResetPasswordRequest request) {

        passwordResetService.resetPassword(request);

        return ResponseEntity.ok(
                "Password reset successfully.");
    }
}