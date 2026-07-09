package com.financepro.financepro.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.financepro.financepro.entity.*;
import com.financepro.financepro.enums.RiskCategory;
import com.financepro.financepro.repository.*;
import com.financepro.financepro.service.CreditScoreService;

@Service
public class CreditScoreServiceImpl
        implements CreditScoreService {

    @Autowired
    private LoanApplicationRepository loanRepository;

    @Autowired
    private CreditScoreRepository creditRepository;

    @Override
    public CreditScore generateCreditScore(
            Long loanApplicationId) {

        LoanApplication loan =
                loanRepository.findById(loanApplicationId)
                .orElseThrow(() ->
                        new RuntimeException("Loan Not Found"));

        double income =
                loan.getCustomer().getMonthlyIncome();

        int history =
                loan.getCustomer().getCreditHistoryYears();

        int score = 300;

        score += (int) (income / 1000);

        score += history * 20;

        RiskCategory risk;

        if(score >= 750) {
            risk = RiskCategory.LOW;
        }
        else if(score >= 600) {
            risk = RiskCategory.MEDIUM;
        }
        else {
            risk = RiskCategory.HIGH;
        }

        CreditScore creditScore =
                CreditScore.builder()
                .score(score)
                .riskCategory(risk)
                .remarks("Auto Generated")
                .loanApplication(loan)
                .build();

        return creditRepository.save(creditScore);
    }
}