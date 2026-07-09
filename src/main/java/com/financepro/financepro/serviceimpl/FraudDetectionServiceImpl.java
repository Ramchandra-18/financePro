package com.financepro.financepro.serviceimpl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.financepro.financepro.dto.FraudCheckResponse;
import com.financepro.financepro.dto.FraudDashboardResponse;
import com.financepro.financepro.entity.CreditScore;
import com.financepro.financepro.entity.Customer;
import com.financepro.financepro.enums.KycStatus;
import com.financepro.financepro.enums.LoanAccountStatus;
import com.financepro.financepro.repository.CreditScoreRepository;
import com.financepro.financepro.repository.CustomerRepository;
import com.financepro.financepro.repository.LoanRepository;
import com.financepro.financepro.service.FraudDetectionService;

@Service
public class FraudDetectionServiceImpl
        implements FraudDetectionService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private LoanRepository loanRepository;

    @Autowired
    private CreditScoreRepository creditScoreRepository;

    @Override
    public FraudCheckResponse checkFraud(Long customerId) {

        Customer customer = customerRepository
                .findByCustomerId(customerId)
                .orElseThrow(() ->
                        new RuntimeException("Customer not found"));

        int fraudScore = 0;

        boolean duplicatePan =
                customerRepository.existsByPanNumberAndCustomerIdNot(
                        customer.getPanNumber(),
                        customerId);

        if (duplicatePan)
            fraudScore += 50;

        boolean duplicateAadhaar =
                customerRepository.existsByAadhaarNumberAndCustomerIdNot(
                        customer.getAadhaarNumber(),
                        customerId);

        if (duplicateAadhaar)
            fraudScore += 50;

        long activeLoans =
                loanRepository
                        .countByLoanApplicationCustomerCustomerIdAndLoanStatus(
                                customerId,
                                LoanAccountStatus.ACTIVE);

        boolean multipleActiveLoans = activeLoans > 2;

        if (multipleActiveLoans)
            fraudScore += 30;

        boolean kycPending =
                customer.getKycStatus() != KycStatus.VERIFIED;

        if (kycPending)
            fraudScore += 20;

        boolean lowCreditScore = false;

        if (!customer.getLoanApplications().isEmpty()) {

            Long loanApplicationId =
                    customer.getLoanApplications()
                            .get(0)
                            .getLoanApplicationId();

            Optional<CreditScore> credit =
                    creditScoreRepository
                            .findByLoanApplicationLoanApplicationId(
                                    loanApplicationId);

            if (credit.isPresent()) {

                lowCreditScore =
                        credit.get().getScore() < 600;

                if (lowCreditScore)
                    fraudScore += 30;
            }
        }

        String riskLevel;
        String recommendation;

        if (fraudScore >= 60) {

            riskLevel = "HIGH";
            recommendation = "REJECT";

        } else if (fraudScore >= 30) {

            riskLevel = "MEDIUM";
            recommendation = "MANUAL REVIEW";

        } else {

            riskLevel = "LOW";
            recommendation = "APPROVE";
        }

        return FraudCheckResponse.builder()

                .customerId(customerId)

                .fraudScore(fraudScore)

                .riskLevel(riskLevel)

                .duplicatePan(duplicatePan)

                .duplicateAadhaar(duplicateAadhaar)

                .multipleActiveLoans(multipleActiveLoans)

                .kycPending(kycPending)

                .lowCreditScore(lowCreditScore)

                .incomeMismatch(false)

                .recommendation(recommendation)

                .build();
    }

    @Override
    public FraudDashboardResponse dashboard() {

        return FraudDashboardResponse.builder()

                .totalCustomers(customerRepository.count())

                .safeCustomers(0L)

                .mediumRiskCustomers(0L)

                .highRiskCustomers(0L)

                .blockedCustomers(0L)

                .build();
    }

}