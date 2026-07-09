package com.financepro.financepro.serviceimpl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.financepro.financepro.entity.Foreclosure;
import com.financepro.financepro.entity.Loan;
import com.financepro.financepro.enums.LoanAccountStatus;
import com.financepro.financepro.repository.ForeclosureRepository;
import com.financepro.financepro.repository.LoanRepository;
import com.financepro.financepro.service.ForeclosureService;

@Service
public class ForeclosureServiceImpl
        implements ForeclosureService {

    @Autowired
    private LoanRepository loanRepository;

    @Autowired
    private ForeclosureRepository foreclosureRepository;

    @Override
    public Foreclosure calculateForeclosure(Long loanId) {

        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() ->
                        new RuntimeException("Loan Not Found"));

        if (loan.getLoanStatus() ==
                LoanAccountStatus.CLOSED) {

            throw new RuntimeException(
                    "Loan already closed");
        }

        double remainingAmount =
                loan.getApprovedAmount() * 0.30;

        double foreclosureCharges =
                remainingAmount * 0.02;

        double totalPayable =
                remainingAmount + foreclosureCharges;

        Foreclosure foreclosure =
                Foreclosure.builder()
                        .remainingAmount(
                                remainingAmount)
                        .foreclosureCharges(
                                foreclosureCharges)
                        .totalPayable(
                                totalPayable)
                        .closureDate(
                                LocalDate.now())
                        .loan(loan)
                        .build();

        return foreclosureRepository.save(
                foreclosure);
    }

    @Override
    public List<Foreclosure> getAllForeclosures() {

        return foreclosureRepository.findAll();
    }

    @Override
    public Foreclosure getForeclosureByLoan(
            Long loanId) {

        return foreclosureRepository
                .findByLoanLoanId(loanId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Foreclosure Not Found"));
    }
}