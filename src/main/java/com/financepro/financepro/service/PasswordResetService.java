package com.financepro.financepro.service;

import com.financepro.financepro.dto.ForgotPasswordRequest;
import com.financepro.financepro.dto.ResetPasswordRequest;
import com.financepro.financepro.dto.VerifyOtpRequest;

public interface PasswordResetService {

    void sendOtp(ForgotPasswordRequest request);

    void verifyOtp(VerifyOtpRequest request);

    void resetPassword(ResetPasswordRequest request);
}