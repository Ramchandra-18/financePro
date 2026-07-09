package com.financepro.financepro.serviceimpl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.financepro.financepro.entity.EmiSchedule;
import com.financepro.financepro.entity.Loan;
import com.financepro.financepro.repository.EmiScheduleRepository;
import com.financepro.financepro.service.EmiScheduleService;

@Service
public class EmiScheduleServiceImpl
        implements EmiScheduleService {

    @Autowired
    private EmiScheduleRepository emiRepository;

    @Override
    public void generateEmiSchedule(Loan loan) {

        double principal = loan.getApprovedAmount();
        double annualRate = loan.getInterestRate();
        int months = loan.getTenureMonths();

        double monthlyRate = annualRate / (12 * 100);

        double emi =
                (principal * monthlyRate *
                        Math.pow(1 + monthlyRate, months))
                        /
                        (Math.pow(1 + monthlyRate, months) - 1);

        double remainingPrincipal = principal;

        List<EmiSchedule> emis = new ArrayList<>();

        for (int i = 1; i <= months; i++) {

            double interest =
                    remainingPrincipal * monthlyRate;

            double principalAmount =
                    emi - interest;

            remainingPrincipal -= principalAmount;

            EmiSchedule schedule =
                    EmiSchedule.builder()
                            .emiNumber(i)
                            .emiAmount(
                                    Math.round(emi * 100.0) / 100.0)
                            .principalAmount(
                                    Math.round(principalAmount * 100.0) / 100.0)
                            .interestAmount(
                                    Math.round(interest * 100.0) / 100.0)
                            .dueDate(
                                    loan.getStartDate().plusMonths(i))
                            .paid(false)
                            .loan(loan)
                            .build();

            emis.add(schedule);
        }

        emiRepository.saveAll(emis);
    }

    @Override
    public List<EmiSchedule> getLoanEmis(
            Long loanId) {

        return emiRepository.findByLoanLoanId(loanId);
    }
}