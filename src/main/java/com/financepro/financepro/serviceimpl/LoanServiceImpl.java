package com.financepro.financepro.serviceimpl;

import java.time.LocalDate;
import com.financepro.financepro.kafka.consumer.LoanApprovedConsumer;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.financepro.financepro.entity.AuditLog;
import com.financepro.financepro.entity.EligibilityResult;
import com.financepro.financepro.entity.Loan;
import com.financepro.financepro.entity.LoanApplication;
import com.financepro.financepro.enums.EligibilityStatus;
import com.financepro.financepro.enums.KycStatus;
import com.financepro.financepro.enums.LoanAccountStatus;
import com.financepro.financepro.exception.EligibilityException;
import com.financepro.financepro.exception.LoanNotFoundException;
import com.financepro.financepro.kafka.consumer.LoanApprovedConsumer;
import com.financepro.financepro.kafka.event.LoanApprovedEvent;
import com.financepro.financepro.kafka.producer.LoanApprovedProducer;
import com.financepro.financepro.repository.AuditLogRepository;
import com.financepro.financepro.repository.EligibilityResultRepository;
import com.financepro.financepro.repository.LoanApplicationRepository;
import com.financepro.financepro.repository.LoanRepository;
import com.financepro.financepro.service.EmailService;
import com.financepro.financepro.service.EmiScheduleService;
import com.financepro.financepro.service.LoanService;

@Service
public class LoanServiceImpl implements LoanService {

    @Autowired
    private LoanRepository loanRepository;
    @Autowired
    private EmiScheduleService emiScheduleService;
    @Autowired
    private LoanApprovedProducer loanApprovedProducer;
    
    @Autowired
    private LoanApplicationRepository loanApplicationRepository;
    

    @Autowired
    private EligibilityResultRepository eligibilityRepository;

    @Autowired
    private EmailService emailService;

    @Autowired
    private AuditLogRepository auditLogRepository;

    @Override
    public Loan createLoan(Long loanApplicationId) {

        LoanApplication application =
                loanApplicationRepository.findById(loanApplicationId)
                .orElseThrow(() ->
                        new RuntimeException("Loan Application Not Found"));

        // KYC Verification Check
        if (application.getCustomer().getKycStatus()
                != KycStatus.VERIFIED) {

            throw new RuntimeException(
                    "Customer KYC Not Verified");
        }

        EligibilityResult result =
                eligibilityRepository
                .findByLoanApplicationLoanApplicationId(
                        loanApplicationId)
                .orElseThrow(() ->
                        new EligibilityException(
                                "Eligibility Not Found"));

        if (result.getStatus() != EligibilityStatus.APPROVED) {

            throw new RuntimeException(
                    "Loan cannot be created. Eligibility not approved.");
        }

        Loan loan = Loan.builder()
                .loanNumber("FIN-" +
                        UUID.randomUUID().toString().substring(0, 8))
                .approvedAmount(result.getEligibleAmount())
                .interestRate(application.getInterestRate())
                .tenureMonths(application.getTenureMonths())
                .startDate(LocalDate.now())
                .endDate(
                        LocalDate.now()
                                .plusMonths(
                                        application.getTenureMonths()))
                .loanStatus(LoanAccountStatus.ACTIVE)
                .loanApplication(application)
                .build();

        Loan savedLoan = loanRepository.save(loan);

        // Publish Kafka Event
        loanApprovedProducer.publish(
                LoanApprovedEvent.builder()
                        .loanId(savedLoan.getLoanId())
                        .loanNumber(savedLoan.getLoanNumber())
                        .customerId(
                                savedLoan.getLoanApplication()
                                        .getCustomer()
                                        .getCustomerId())
                        .customerName(
                                savedLoan.getLoanApplication()
                                        .getCustomer()
                                        .getUser()
                                        .getFullName())
                        .customerEmail(
                                savedLoan.getLoanApplication()
                                        .getCustomer()
                                        .getUser()
                                        .getEmail())
                        .approvedAmount(savedLoan.getApprovedAmount())
                        .approvedBy("ADMIN")
                        .approvedAt(LocalDateTime.now())
                        .build());

        // Generate EMI
        emiScheduleService.generateEmiSchedule(savedLoan);

        return savedLoan;
    }

    @Override
    public Loan closeLoan(Long loanId) {

        Loan loan = loanRepository.findById(loanId)
        		.orElseThrow(() ->
                new LoanNotFoundException(
                        "Loan Not Found"));

        loan.setLoanStatus(
                LoanAccountStatus.CLOSED);

        Loan closedLoan =
                loanRepository.save(loan);

        auditLogRepository.save(
                AuditLog.builder()
                        .action("LOAN_CLOSED")
                        .performedBy(
                                loan.getLoanApplication()
                                        .getCustomer()
                                        .getUser()
                                        .getEmail())
                        .description(
                                "Loan Closed : "
                                        + loan.getLoanNumber())
                        .actionTime(
                                LocalDateTime.now())
                        .build());

        return closedLoan;
    }

    @Override
    public List<Loan> getActiveLoans() {

        return loanRepository.findByLoanStatus(
                LoanAccountStatus.ACTIVE);
    }

    @Override
    public List<Loan> getClosedLoans() {

        return loanRepository.findByLoanStatus(
                LoanAccountStatus.CLOSED);
    }
    @Override
    public List<Loan> searchLoansByMinAmount(
            Double amount) {

        return loanRepository
                .findByApprovedAmountGreaterThanEqual(
                        amount);
    }

    @Override
    public List<Loan> searchLoansByMaxAmount(
            Double amount) {

        return loanRepository
                .findByApprovedAmountLessThanEqual(
                        amount);
    }

    @Override
    public Double getTotalLoanAmount() {

        return loanRepository.findAll()
                .stream()
                .mapToDouble(
                        Loan::getApprovedAmount)
                .sum();
    }

    @Override
    public Double getAverageLoanAmount() {

        List<Loan> loans =
                loanRepository.findAll();

        if (loans.isEmpty()) {
            return 0.0;
        }

        return loans.stream()
                .mapToDouble(
                        Loan::getApprovedAmount)
                .average()
                .orElse(0.0);
    }
}