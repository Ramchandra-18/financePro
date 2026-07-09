package com.financepro.financepro.serviceimpl;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.financepro.financepro.dto.LoanApplicationDTO;
import com.financepro.financepro.entity.Customer;
import com.financepro.financepro.entity.LoanApplication;
import com.financepro.financepro.enums.LoanStatus;
import com.financepro.financepro.exception.CustomerNotFoundException;
import com.financepro.financepro.repository.CustomerRepository;
import com.financepro.financepro.repository.LoanApplicationRepository;
import com.financepro.financepro.service.LoanApplicationService;

@Service
public class LoanApplicationServiceImpl
        implements LoanApplicationService {

    @Autowired
    private LoanApplicationRepository loanRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public LoanApplication applyLoan(LoanApplicationDTO dto) {

        Customer customer = customerRepository
                .findById(dto.getCustomerId())
                .orElseThrow(() ->
                new CustomerNotFoundException(
                        "Customer Not Found"));

        LoanApplication loan = LoanApplication.builder()
                .requestedAmount(dto.getRequestedAmount())
                .loanType(dto.getLoanType())
                .tenureMonths(dto.getTenureMonths())
                .interestRate(dto.getInterestRate())
                .remarks(dto.getRemarks())
                .applicationDate(LocalDate.now())
                .status(LoanStatus.PENDING)
                .customer(customer)
                .build();

        return loanRepository.save(loan);
    }
}