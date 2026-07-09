package com.financepro.financepro.serviceimpl;

import java.util.List;
import com.financepro.financepro.dto.ReportSummaryDTO;
import com.financepro.financepro.enums.LoanAccountStatus;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.financepro.financepro.dto.report.*;

import com.financepro.financepro.repository.*;
import com.financepro.financepro.service.ReportService;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private LoanRepository loanRepository;
    @Autowired
    private RecoveryCaseRepository recoveryRepository;

    @Autowired
    private PenaltyRepository penaltyRepository;
    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    @Override
    public List<LoanReportDTO> getLoanReport() {

        return loanRepository.findAll()
                .stream()
                .map(loan -> new LoanReportDTO(
                        loan.getLoanId(),
                        loan.getLoanApplication()
                                .getCustomer()
                                .getUser()
                                .getFullName(),
                        loan.getApprovedAmount(),
                        loan.getLoanStatus()))
                .collect(Collectors.toList());
    }

    @Override
    public List<CustomerReportDTO> getCustomerReport() {

        return customerRepository.findAll()
                .stream()
                .map(customer -> new CustomerReportDTO(
                        customer.getCustomerId(),
                        customer.getUser().getFullName(),
                        customer.getPanNumber(),
                        customer.getMonthlyIncome()))
                .collect(Collectors.toList());
    }

    @Override
    public List<PaymentReportDTO> getPaymentReport() {

        return paymentRepository.findAll()
                .stream()
                .map(payment -> new PaymentReportDTO(
                        payment.getPaymentId(),
                        payment.getAmount(),
                        payment.getPaymentDate(),
                        payment.getPaymentMode()))
                .collect(Collectors.toList());
    }
    @Override
    public ReportSummaryDTO getSummary() {

        Long totalCustomers =
                customerRepository.count();

        Long totalLoans =
                loanRepository.count();

        Long activeLoans =
                loanRepository.countByLoanStatus(
                        LoanAccountStatus.ACTIVE);

        Long closedLoans =
                loanRepository.countByLoanStatus(
                        LoanAccountStatus.CLOSED);

        Long totalPayments =
                paymentRepository.count();

        Long totalRecoveryCases =
                recoveryRepository.count();

        Long totalPenalties =
                penaltyRepository.count();

        Double totalLoanAmount =
                loanRepository.findAll()
                        .stream()
                        .mapToDouble(
                                loan -> loan.getApprovedAmount())
                        .sum();

        return ReportSummaryDTO.builder()
                .totalCustomers(totalCustomers)
                .totalLoans(totalLoans)
                .activeLoans(activeLoans)
                .closedLoans(closedLoans)
                .totalPayments(totalPayments)
                .totalRecoveryCases(totalRecoveryCases)
                .totalPenalties(totalPenalties)
                .totalLoanAmount(totalLoanAmount)
                .build();
    }
}