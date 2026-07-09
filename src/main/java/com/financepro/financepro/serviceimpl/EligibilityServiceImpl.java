package com.financepro.financepro.serviceimpl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.financepro.financepro.entity.CreditScore;
import com.financepro.financepro.entity.EligibilityResult;
import com.financepro.financepro.entity.LoanApplication;
import com.financepro.financepro.enums.EligibilityStatus;
import com.financepro.financepro.repository.CreditScoreRepository;
import com.financepro.financepro.repository.EligibilityResultRepository;
import com.financepro.financepro.repository.LoanApplicationRepository;
import com.financepro.financepro.service.EligibilityService;

@Service
public class EligibilityServiceImpl implements EligibilityService {

    @Autowired
    private LoanApplicationRepository loanRepository;

    @Autowired
    private CreditScoreRepository creditScoreRepository;

    @Autowired
    private EligibilityResultRepository eligibilityRepository;

    @Override
    public EligibilityResult evaluate(Long loanApplicationId) {

        Optional<EligibilityResult> existing =
                eligibilityRepository
                        .findByLoanApplicationLoanApplicationId(
                                loanApplicationId);

        if (existing.isPresent()) {
            return existing.get();
        }

        LoanApplication loan =
                loanRepository.findById(loanApplicationId)
                        .orElseThrow(() ->
                                new RuntimeException("Loan Not Found"));

        CreditScore creditScore =
                creditScoreRepository
                        .findByLoanApplicationLoanApplicationId(
                                loanApplicationId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Credit Score Not Found"));

        double income =
                loan.getCustomer().getMonthlyIncome();

        int score =
                creditScore.getScore();

        double eligibleAmount =
                income * 20;

        EligibilityStatus status;
        String remarks;

        if (income < 10000 || score < 400) {

            status = EligibilityStatus.REJECTED;
            remarks = "Low income or poor credit score";

        } else if (score >= 400 && score < 600) {

            status = EligibilityStatus.MANUAL_REVIEW;
            remarks = "Requires manager review";

        } else {

            status = EligibilityStatus.APPROVED;
            remarks = "Eligible for loan";
        }

        EligibilityResult result =
                EligibilityResult.builder()
                        .eligibleAmount(eligibleAmount)
                        .status(status)
                        .remarks(remarks)
                        .loanApplication(loan)
                        .build();

        return eligibilityRepository.save(result);
    }

    @Override
    public EligibilityResult approveEligibility(
            Long loanApplicationId) {

        EligibilityResult result =
                eligibilityRepository
                        .findByLoanApplicationLoanApplicationId(
                                loanApplicationId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Eligibility Not Found"));

        result.setStatus(
                EligibilityStatus.APPROVED);

        result.setRemarks(
                "Approved By Manager");

        return eligibilityRepository.save(result);
    }

    @Override
    public EligibilityResult rejectEligibility(
            Long loanApplicationId) {

        EligibilityResult result =
                eligibilityRepository
                        .findByLoanApplicationLoanApplicationId(
                                loanApplicationId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Eligibility Not Found"));

        result.setStatus(
                EligibilityStatus.REJECTED);

        result.setRemarks(
                "Rejected By Manager");

        return eligibilityRepository.save(result);
    }
}