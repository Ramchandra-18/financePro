package com.financepro.financepro.service;

import java.util.List;

import com.financepro.financepro.dto.AmortizationRow;
import com.financepro.financepro.dto.LoanCalculatorRequest;
import com.financepro.financepro.dto.LoanCalculatorResponse;

public interface LoanCalculatorService {

    LoanCalculatorResponse calculateLoan(
            LoanCalculatorRequest request);

    List<AmortizationRow> getAmortizationSchedule(
            LoanCalculatorRequest request);
}