package com.financepro.financepro.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.financepro.financepro.dto.AmortizationRow;
import com.financepro.financepro.dto.LoanCalculatorRequest;
import com.financepro.financepro.dto.LoanCalculatorResponse;
import com.financepro.financepro.service.LoanCalculatorService;

@Service
public class LoanCalculatorServiceImpl
        implements LoanCalculatorService {

    @Override
    public LoanCalculatorResponse calculateLoan(
            LoanCalculatorRequest request) {

        double principal = request.getLoanAmount();
        double annualRate = request.getInterestRate();
        int months = request.getTenureMonths();

        double monthlyRate = annualRate / 12 / 100;

        double emi =
                (principal * monthlyRate *
                        Math.pow(1 + monthlyRate, months))
                        /
                        (Math.pow(1 + monthlyRate, months) - 1);

        double totalAmount = emi * months;

        double totalInterest = totalAmount - principal;

        return LoanCalculatorResponse.builder()
                .monthlyEmi(round(emi))
                .totalInterest(round(totalInterest))
                .totalAmountPayable(round(totalAmount))
                .build();
    }

    @Override
    public List<AmortizationRow> getAmortizationSchedule(
            LoanCalculatorRequest request) {

        List<AmortizationRow> schedule =
                new ArrayList<>();

        double principal = request.getLoanAmount();
        double annualRate = request.getInterestRate();
        int months = request.getTenureMonths();

        double monthlyRate = annualRate / 12 / 100;

        double emi =
                (principal * monthlyRate *
                        Math.pow(1 + monthlyRate, months))
                        /
                        (Math.pow(1 + monthlyRate, months) - 1);

        double balance = principal;

        for (int i = 1; i <= months; i++) {

            double interest = balance * monthlyRate;

            double principalPaid = emi - interest;

            balance -= principalPaid;

            if (balance < 0) {
                balance = 0;
            }

            schedule.add(
                    AmortizationRow.builder()
                            .emiNumber(i)
                            .principal(round(principalPaid))
                            .interest(round(interest))
                            .balance(round(balance))
                            .build());
        }

        return schedule;
    }

    private Double round(Double value) {

        return Math.round(value * 100.0) / 100.0;
    }
}