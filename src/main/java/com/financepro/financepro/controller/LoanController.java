package com.financepro.financepro.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.financepro.financepro.entity.Loan;
import com.financepro.financepro.repository.LoanRepository;
import com.financepro.financepro.service.LoanService;

@RestController
@RequestMapping("/loans")
public class LoanController {

    @Autowired
    private LoanService loanService;

    @Autowired
    private LoanRepository loanRepository;

    @PreAuthorize("hasRole('MANAGER')")
    @PostMapping("/{loanApplicationId}")
    public Loan createLoan(
            @PathVariable Long loanApplicationId) {

        return loanService.createLoan(
                loanApplicationId);
    }

    @GetMapping
    public List<Loan> getAllLoans() {

        return loanRepository.findAll();
    }

    @PreAuthorize("hasRole('MANAGER')")
    @PostMapping("/{loanId}/close")
    public Loan closeLoan(
            @PathVariable Long loanId) {

        return loanService.closeLoan(
                loanId);
    }

    @GetMapping("/active")
    public List<Loan> getActiveLoans() {

        return loanService.getActiveLoans();
    }

    @GetMapping("/closed")
    public List<Loan> getClosedLoans() {

        return loanService.getClosedLoans();
    }
    @GetMapping("/amount/min/{amount}")
    public List<Loan> searchByMinAmount(
            @PathVariable Double amount) {

        return loanService
                .searchLoansByMinAmount(
                        amount);
    }

    @GetMapping("/amount/max/{amount}")
    public List<Loan> searchByMaxAmount(
            @PathVariable Double amount) {

        return loanService
                .searchLoansByMaxAmount(
                        amount);
    }

    @GetMapping("/analytics/total")
    public Double totalLoanAmount() {

        return loanService
                .getTotalLoanAmount();
    }

    @GetMapping("/analytics/average")
    public Double averageLoanAmount() {

        return loanService
                .getAverageLoanAmount();
    }
}