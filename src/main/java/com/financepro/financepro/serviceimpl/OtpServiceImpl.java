package com.financepro.financepro.serviceimpl;

import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.financepro.financepro.dto.OtpResponse;
import com.financepro.financepro.dto.RefreshTokenResponse;
import com.financepro.financepro.dto.VerifyOtpRequest;
import com.financepro.financepro.entity.Otp;
import com.financepro.financepro.entity.User;
import com.financepro.financepro.exception.InvalidRequestException;
import com.financepro.financepro.exception.ResourceNotFoundException;
import com.financepro.financepro.repository.OtpRepository;
import com.financepro.financepro.repository.UserRepository;
import com.financepro.financepro.service.EmailService;
import com.financepro.financepro.service.OtpService;
import com.financepro.financepro.service.RefreshTokenService;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class OtpServiceImpl implements OtpService {

    @Autowired
    private OtpRepository otpRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EmailService emailService;

    @Autowired
    private RefreshTokenService refreshTokenService;

    private final Random random = new Random();

    private String generateOtp() {
        return String.valueOf(100000 + random.nextInt(900000));
    }

    @Override
    public OtpResponse sendOtp(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        otpRepository.deleteByEmail(email);

        String otp = generateOtp();

        Otp otpEntity = Otp.builder()
                .email(email)
                .otp(otp)
                .expiryTime(LocalDateTime.now().plusMinutes(5))
                .build();

        otpRepository.save(otpEntity);

        String body = """
                Dear %s,

                Your FinancePro Login OTP is:

                %s

                This OTP is valid for 5 minutes.

                Do not share this OTP with anyone.

                Regards,
                FinancePro Team
                """.formatted(user.getFullName(), otp);

        emailService.sendEmail(
                email,
                "FinancePro Login OTP",
                body);

        return new OtpResponse("OTP sent successfully.");
    }

    @Override
    public RefreshTokenResponse verifyOtp(
            VerifyOtpRequest request) {

        Otp otp = otpRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new InvalidRequestException("OTP not found."));

        if (otp.getExpiryTime().isBefore(LocalDateTime.now())) {
            otpRepository.delete(otp);
            throw new InvalidRequestException("OTP has expired.");
        }

        if (!otp.getOtp().equals(request.getOtp())) {
            throw new InvalidRequestException("Invalid OTP.");
        }
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        user.setOtpVerified(true);
        userRepository.save(user);

        otpRepository.delete(otp);

        return refreshTokenService.login(request.getEmail());
    }

    @Override
    public OtpResponse resendOtp(String email) {

        otpRepository.deleteByEmail(email);

        return sendOtp(email);
    }
}