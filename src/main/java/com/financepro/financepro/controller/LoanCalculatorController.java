package com.financepro.financepro.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.financepro.financepro.dto.AmortizationRow;
import com.financepro.financepro.dto.LoanCalculatorRequest;
import com.financepro.financepro.dto.LoanCalculatorResponse;
import com.financepro.financepro.service.LoanCalculatorService;

@RestController
@RequestMapping("/loan-calculator")
public class LoanCalculatorController {

    @Autowired
    private LoanCalculatorService loanCalculatorService;

    @PostMapping("/calculate")
    public LoanCalculatorResponse calculate(
            @RequestBody LoanCalculatorRequest request) {

        return loanCalculatorService.calculateLoan(
                request);
    }

    @PostMapping("/amortization")
    public List<AmortizationRow> amortization(
            @RequestBody LoanCalculatorRequest request) {

        return loanCalculatorService
                .getAmortizationSchedule(request);
    }
}