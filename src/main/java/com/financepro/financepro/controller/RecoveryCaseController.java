package com.financepro.financepro.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.financepro.financepro.dto.RecoveryRequest;
import com.financepro.financepro.entity.RecoveryCase;
import com.financepro.financepro.service.RecoveryCaseService;

@RestController
@RequestMapping("/recovery")
public class RecoveryCaseController {

    @Autowired
    private RecoveryCaseService service;

    @PostMapping
    public RecoveryCase createCase(
            @RequestBody RecoveryRequest request) {

        return service.createRecoveryCase(
                request.getLoanId(),
                request.getAgentId(),
                request.getRemarks());
    }

    @GetMapping
    public List<RecoveryCase> getAllCases() {

        return service.getAllCases();
    }
    @GetMapping("/loan/{loanId}")
    public List<RecoveryCase> getCasesByLoan(
            @PathVariable Long loanId) {

        return service.getCasesByLoan(
                loanId);
    }

    @GetMapping("/agent/{agentId}")
    public List<RecoveryCase> getCasesByAgent(
            @PathVariable Long agentId) {

        return service.getCasesByAgent(
                agentId);
    }

    @PutMapping("/close/{recoveryId}")
    public RecoveryCase closeCase(
            @PathVariable Long recoveryId) {

        return service.closeCase(
                recoveryId);
    }
}