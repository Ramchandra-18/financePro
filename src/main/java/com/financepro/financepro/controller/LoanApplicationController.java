package com.financepro.financepro.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.financepro.financepro.dto.LoanApplicationDTO;
import com.financepro.financepro.entity.LoanApplication;
import com.financepro.financepro.repository.LoanApplicationRepository;
import com.financepro.financepro.service.LoanApplicationService;

@RestController
@RequestMapping("/loan-applications")
public class LoanApplicationController {

    @Autowired
    private LoanApplicationService loanService;
    @Autowired
    private LoanApplicationRepository loanApplicationRepository;
    @PostMapping
    public LoanApplication applyLoan(
            @RequestBody LoanApplicationDTO dto) {

        return loanService.applyLoan(dto);
    }
    @GetMapping
    public List<LoanApplication> getAllLoanApplications() {
        return loanApplicationRepository.findAll();
    }
}