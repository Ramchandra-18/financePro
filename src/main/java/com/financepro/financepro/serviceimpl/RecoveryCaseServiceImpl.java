package com.financepro.financepro.serviceimpl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.financepro.financepro.entity.*;
import com.financepro.financepro.enums.RecoveryStatus;
import com.financepro.financepro.exception.LoanNotFoundException;
import com.financepro.financepro.exception.RecoveryCaseNotFoundException;
import com.financepro.financepro.exception.ResourceNotFoundException;
import com.financepro.financepro.repository.*;
import com.financepro.financepro.service.RecoveryCaseService;

@Service
public class RecoveryCaseServiceImpl
        implements RecoveryCaseService {

    @Autowired
    private RecoveryCaseRepository recoveryRepository;

    @Autowired
    private LoanRepository loanRepository;

    @Autowired
    private CollectionAgentRepository agentRepository;

    @Override
    public RecoveryCase createRecoveryCase(
            Long loanId,
            Long agentId,
            String remarks) {

        Loan loan =
                loanRepository.findById(loanId)
                .orElseThrow(() ->
                new LoanNotFoundException(
                        "Loan Not Found"));

        CollectionAgent agent =
                agentRepository.findById(agentId)
                .orElseThrow(() ->
                new ResourceNotFoundException(
                        "Agent Not Found"));

        RecoveryCase recoveryCase =
                RecoveryCase.builder()
                .createdDate(LocalDate.now())
                .remarks(remarks)
                .status(RecoveryStatus.OPEN)
                .loan(loan)
                .agent(agent)
                .build();

        return recoveryRepository.save(recoveryCase);
    }

    @Override
    public List<RecoveryCase> getAllCases() {

        return recoveryRepository.findAll();
    }
    @Override
    public List<RecoveryCase> getCasesByLoan(
            Long loanId) {

        return recoveryRepository
                .findByLoanLoanId(loanId);
    }

    @Override
    public List<RecoveryCase> getCasesByAgent(
            Long agentId) {

        return recoveryRepository
                .findByAgentAgentId(agentId);
    }

    @Override
    public RecoveryCase closeCase(
            Long recoveryId) {

        RecoveryCase recoveryCase =
                recoveryRepository.findById(recoveryId)
                .orElseThrow(() ->
                new RecoveryCaseNotFoundException(
                        "Recovery Case Not Found"));

        recoveryCase.setStatus(
                RecoveryStatus.CLOSED);

        return recoveryRepository.save(
                recoveryCase);
    }
}