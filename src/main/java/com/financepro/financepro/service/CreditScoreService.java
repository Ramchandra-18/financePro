package com.financepro.financepro.service;

import com.financepro.financepro.entity.CreditScore;

public interface CreditScoreService {

    CreditScore generateCreditScore(Long loanApplicationId);
    
}