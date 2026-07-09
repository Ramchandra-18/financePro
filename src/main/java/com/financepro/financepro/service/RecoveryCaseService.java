package com.financepro.financepro.service;

import java.util.List;

import com.financepro.financepro.entity.RecoveryCase;

public interface RecoveryCaseService {

    RecoveryCase createRecoveryCase(
            Long loanId,
            Long agentId,
            String remarks);

    List<RecoveryCase> getAllCases();

    List<RecoveryCase> getCasesByLoan(
            Long loanId);

    List<RecoveryCase> getCasesByAgent(
            Long agentId);

    RecoveryCase closeCase(
            Long recoveryId);
}