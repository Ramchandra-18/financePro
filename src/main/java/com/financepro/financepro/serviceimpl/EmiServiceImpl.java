package com.financepro.financepro.serviceimpl;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.financepro.financepro.entity.EmiSchedule;
import com.financepro.financepro.entity.Loan;
import com.financepro.financepro.repository.EmiScheduleRepository;
import com.financepro.financepro.repository.LoanRepository;
import com.financepro.financepro.service.EmiService;

@Service
public class EmiServiceImpl implements EmiService {

    @Autowired
    private LoanRepository loanRepository;

    @Autowired
    private EmiScheduleRepository emiRepository;

    @Override
    public void generateSchedule(Long loanId) {

        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() ->
                        new RuntimeException("Loan Not Found"));

        double principal = loan.getApprovedAmount();

        double monthlyRate =
                loan.getInterestRate() / 12 / 100;

        int tenure = loan.getTenureMonths();

        double emi =
                (principal * monthlyRate *
                        Math.pow(1 + monthlyRate, tenure))
                        /
                        (Math.pow(1 + monthlyRate, tenure) - 1);

        for (int i = 1; i <= tenure; i++) {

            EmiSchedule schedule =
                    EmiSchedule.builder()
                            .emiNumber(i)
                            .emiAmount(emi)
                            .principalAmount(principal / tenure)
                            .interestAmount(emi - (principal / tenure))
                            .dueDate(
                                    loan.getStartDate()
                                            .plusMonths(i))
                            .paid(false)
                            .loan(loan)
                            .build();

            emiRepository.save(schedule);
        }
    }
}