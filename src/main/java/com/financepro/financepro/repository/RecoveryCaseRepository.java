package com.financepro.financepro.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.financepro.financepro.entity.RecoveryCase;
import com.financepro.financepro.enums.RecoveryStatus;

public interface RecoveryCaseRepository
        extends JpaRepository<RecoveryCase, Long> {

    List<RecoveryCase> findByStatus(
            RecoveryStatus status);

    List<RecoveryCase> findByLoanLoanId(
            Long loanId);
    long count();
   

    List<RecoveryCase> findByAgentAgentId(
            Long agentId);
}