package com.financepro.financepro.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.financepro.financepro.dto.FraudCheckResponse;
import com.financepro.financepro.dto.FraudDashboardResponse;
import com.financepro.financepro.service.FraudDetectionService;

@RestController
@RequestMapping("/admin/fraud")
public class FraudDetectionController {

    @Autowired
    private FraudDetectionService fraudDetectionService;

    @GetMapping("/check/{customerId}")
    @PreAuthorize("hasRole('ADMIN')")
    public FraudCheckResponse checkFraud(
            @PathVariable Long customerId) {

        return fraudDetectionService.checkFraud(customerId);
    }

    @GetMapping("/dashboard")
    @PreAuthorize("hasRole('ADMIN')")
    public FraudDashboardResponse dashboard() {

        return fraudDetectionService.dashboard();
    }

}