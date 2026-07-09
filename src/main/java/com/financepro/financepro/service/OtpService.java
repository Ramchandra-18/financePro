package com.financepro.financepro.service;

import com.financepro.financepro.dto.OtpResponse;
import com.financepro.financepro.dto.VerifyOtpRequest;
import com.financepro.financepro.dto.RefreshTokenResponse;

public interface OtpService {

    OtpResponse sendOtp(String email);

    RefreshTokenResponse verifyOtp(VerifyOtpRequest request);

    OtpResponse resendOtp(String email);

}