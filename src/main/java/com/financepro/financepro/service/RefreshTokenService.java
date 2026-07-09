package com.financepro.financepro.service;

import com.financepro.financepro.dto.RefreshTokenResponse;

public interface RefreshTokenService {

    RefreshTokenResponse login(
            String email);

    RefreshTokenResponse refreshToken(
            String refreshToken);
}