package com.financepro.financepro.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.financepro.financepro.entity.EligibilityResult;
import com.financepro.financepro.service.EligibilityService;

@RestController
@RequestMapping("/eligibility")
public class EligibilityController {

    @Autowired
    private EligibilityService eligibilityService;

    @PostMapping("/{loanId}")
    public EligibilityResult evaluate(
            @PathVariable Long loanId) {

        return eligibilityService.evaluate(loanId);
    }
    @PreAuthorize("hasRole('MANAGER')")
    @PutMapping("/approve/{loanApplicationId}")
    public EligibilityResult approveEligibility(
            @PathVariable Long loanApplicationId) {

        return eligibilityService
                .approveEligibility(
                        loanApplicationId);
    }
    @PreAuthorize("hasRole('MANAGER')")
    @PutMapping("/reject/{loanApplicationId}")
    public EligibilityResult rejectEligibility(
            @PathVariable Long loanApplicationId) {

        return eligibilityService
                .rejectEligibility(
                        loanApplicationId);
    }
}