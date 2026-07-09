package com.financepro.financepro.service;

import java.util.List;

import com.financepro.financepro.entity.Loan;

public interface LoanService {

    Loan createLoan(Long loanApplicationId);

    Loan closeLoan(Long loanId);

    List<Loan> getActiveLoans();

    List<Loan> getClosedLoans();
    List<Loan> searchLoansByMinAmount(
            Double amount);

    List<Loan> searchLoansByMaxAmount(
            Double amount);

    Double getTotalLoanAmount();

    Double getAverageLoanAmount();
}