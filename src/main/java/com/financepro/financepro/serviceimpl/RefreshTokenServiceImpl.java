package com.financepro.financepro.serviceimpl;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.financepro.financepro.dto.RefreshTokenResponse;
import com.financepro.financepro.entity.RefreshToken;
import com.financepro.financepro.entity.User;
import com.financepro.financepro.exception.InvalidRequestException;
import com.financepro.financepro.exception.ResourceNotFoundException;
import com.financepro.financepro.repository.RefreshTokenRepository;
import com.financepro.financepro.repository.UserRepository;
import com.financepro.financepro.security.JwtUtil;
import com.financepro.financepro.service.RefreshTokenService;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class RefreshTokenServiceImpl
        implements RefreshTokenService {

    @Autowired
    private RefreshTokenRepository refreshTokenRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public RefreshTokenResponse login(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User Not Found"));

        RefreshToken token = refreshTokenRepository
                .findByUserUserId(user.getUserId())
                .orElse(null);

        // Generate Access Token
        String accessToken = jwtUtil.generateToken(
                user.getEmail(),
                user.getRole().name());

        // Reuse existing refresh token if still valid
        if (token != null &&
                token.getExpiryDate().isAfter(LocalDateTime.now())) {

            return new RefreshTokenResponse(
                    accessToken,
                    token.getToken());
        }

        // Create new refresh token
        String refreshToken = UUID.randomUUID().toString();

        if (token == null) {
            token = RefreshToken.builder()
                    .user(user)
                    .build();
        }

        token.setToken(refreshToken);
        token.setExpiryDate(LocalDateTime.now().plusDays(7));

        refreshTokenRepository.save(token);

        return new RefreshTokenResponse(
                accessToken,
                refreshToken);
    }

    @Override
    public RefreshTokenResponse refreshToken(
            String refreshToken) {

        RefreshToken token =
                refreshTokenRepository
                        .findByToken(refreshToken)
                        .orElseThrow(() ->
                                new InvalidRequestException(
                                        "Invalid Refresh Token"));

        if (token.getExpiryDate()
                .isBefore(LocalDateTime.now())) {

            throw new InvalidRequestException(
                    "Refresh Token Expired");
        }

        User user = token.getUser();

        String accessToken =
                jwtUtil.generateToken(
                        user.getEmail(),
                        user.getRole().name());

        return new RefreshTokenResponse(
                accessToken,
                refreshToken);
    }
}