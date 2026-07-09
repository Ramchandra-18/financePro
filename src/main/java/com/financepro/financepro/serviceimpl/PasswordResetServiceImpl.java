package com.financepro.financepro.serviceimpl;

import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.financepro.financepro.dto.ForgotPasswordRequest;
import com.financepro.financepro.dto.ResetPasswordRequest;
import com.financepro.financepro.dto.VerifyOtpRequest;
import com.financepro.financepro.entity.PasswordResetOtp;
import com.financepro.financepro.entity.User;
import com.financepro.financepro.exception.InvalidRequestException;
import com.financepro.financepro.exception.ResourceNotFoundException;
import com.financepro.financepro.repository.PasswordResetOtpRepository;
import com.financepro.financepro.repository.UserRepository;
import com.financepro.financepro.service.EmailService;
import com.financepro.financepro.service.PasswordResetService;

import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PasswordResetServiceImpl
        implements PasswordResetService {

    @Autowired
    private PasswordResetOtpRepository otpRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EmailService emailService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void sendOtp(ForgotPasswordRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User Not Found"));

        otpRepository.deleteByEmail(user.getEmail());

        String otp = String.valueOf(
                100000 + new Random().nextInt(900000));

        PasswordResetOtp resetOtp =
                PasswordResetOtp.builder()
                        .email(user.getEmail())
                        .otp(otp)
                        .expiryTime(
                                LocalDateTime.now().plusMinutes(5))
                        .verified(false)
                        .build();

        otpRepository.save(resetOtp);

        emailService.sendEmail(
                user.getEmail(),
                "FinancePro Password Reset OTP",
                "Dear " + user.getFullName()
                        + ",\n\nYour OTP is: "
                        + otp
                        + "\n\nThis OTP is valid for 5 minutes."
                        + "\n\nFinancePro Team");
    }

    @Override
    public void verifyOtp(VerifyOtpRequest request) {

        PasswordResetOtp otp =
                otpRepository.findTopByEmailOrderByOtpIdDesc(
                        request.getEmail())
                .orElseThrow(() ->
                        new ResourceNotFoundException("OTP Not Found"));

        if (otp.getExpiryTime().isBefore(LocalDateTime.now())) {
            throw new InvalidRequestException("OTP Expired");
        }

        if (!otp.getOtp().equals(request.getOtp())) {
            throw new InvalidRequestException("Invalid OTP");
        }

        otp.setVerified(true);

        otpRepository.save(otp);
    }

    @Override
    public void resetPassword(
            ResetPasswordRequest request) {

        PasswordResetOtp otp =
                otpRepository.findTopByEmailOrderByOtpIdDesc(
                        request.getEmail())
                .orElseThrow(() ->
                        new ResourceNotFoundException("OTP Not Found"));

        if (!otp.isVerified()) {
            throw new InvalidRequestException(
                    "OTP Verification Required");
        }

        User user =
                userRepository.findByEmail(
                        request.getEmail())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User Not Found"));

        user.setPassword(
                passwordEncoder.encode(
                        request.getNewPassword()));

        userRepository.save(user);

        otpRepository.deleteByEmail(
                request.getEmail());
    }
}