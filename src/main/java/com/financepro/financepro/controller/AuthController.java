package com.financepro.financepro.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.financepro.financepro.dto.LoginRequest;
import com.financepro.financepro.dto.OtpResponse;
import com.financepro.financepro.dto.RefreshTokenRequest;
import com.financepro.financepro.dto.RefreshTokenResponse;
import com.financepro.financepro.dto.SendOtpRequest;
import com.financepro.financepro.dto.VerifyOtpRequest;
import com.financepro.financepro.entity.User;
import com.financepro.financepro.enums.UserStatus;
import com.financepro.financepro.exception.InvalidRequestException;
import com.financepro.financepro.exception.ResourceNotFoundException;
import com.financepro.financepro.repository.UserRepository;
import com.financepro.financepro.service.OtpService;
import com.financepro.financepro.service.RefreshTokenService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private OtpService otpService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private RefreshTokenService refreshTokenService;


     
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Invalid Email"));

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new InvalidRequestException("Invalid Password");
        }

        if (user.getStatus() == UserStatus.PENDING) {
            throw new InvalidRequestException(
                    "Your account is pending admin approval.");
        }

        if (user.getStatus() == UserStatus.REJECTED) {
            throw new InvalidRequestException(
                    "Your registration has been rejected.");
        }

        if (Boolean.TRUE.equals(user.getOtpVerified())) {

            return ResponseEntity.ok(
                    refreshTokenService.login(user.getEmail()));
        }

        return ResponseEntity.ok(
                otpService.sendOtp(user.getEmail()));
    }
    @PostMapping("/verify-otp")
    public RefreshTokenResponse verifyOtp(
            @RequestBody VerifyOtpRequest request) {

        return otpService.verifyOtp(request);
    }
    @PostMapping("/resend-otp")
    public OtpResponse resendOtp(
            @RequestBody SendOtpRequest request) {

        return otpService.resendOtp(request.getEmail());
    }

    @PostMapping("/refresh")
    public RefreshTokenResponse refreshToken(
            @RequestBody RefreshTokenRequest request) {

        return refreshTokenService.refreshToken(
                request.getRefreshToken());
    }
}