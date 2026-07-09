package com.financepro.financepro.service;

import com.financepro.financepro.entity.EligibilityResult;

public interface EligibilityService {

    EligibilityResult evaluate(Long loanApplicationId);

    EligibilityResult approveEligibility(Long loanApplicationId);

    EligibilityResult rejectEligibility(Long loanApplicationId);
}