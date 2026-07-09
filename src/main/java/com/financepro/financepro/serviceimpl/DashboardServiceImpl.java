package com.financepro.financepro.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.financepro.financepro.dto.DashboardResponse;
import com.financepro.financepro.dto.DashboardSummaryDTO;
import com.financepro.financepro.dto.RoleDashboardDTO;
import com.financepro.financepro.enums.LoanAccountStatus;
import com.financepro.financepro.repository.*;
import com.financepro.financepro.service.DashboardService;

@Service
public class DashboardServiceImpl
        implements DashboardService {

    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private PenaltyRepository penaltyRepository;

    @Autowired
    private LoanRepository loanRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private EmiScheduleRepository emiRepository;
    @Autowired
    private RecoveryCaseRepository recoveryRepository;

    @Override
    public DashboardResponse getDashboard() {

        Long totalCustomers =
                customerRepository.count();

        Long totalLoans =
                loanRepository.count();

        Long totalPayments =
                paymentRepository.count();

        Long paidEmis =
                emiRepository.countByPaid(true);

        Long pendingEmis =
                emiRepository.countByPaid(false);

        Double totalLoanAmount =
                loanRepository.findAll()
                        .stream()
                        .mapToDouble(
                                loan -> loan.getApprovedAmount())
                        .sum();

        return new DashboardResponse(
                totalCustomers,
                totalLoans,
                totalLoanAmount,
                totalPayments,
                pendingEmis,
                paidEmis);
    }
    @Override
    public DashboardSummaryDTO getSummary() {

        return DashboardSummaryDTO.builder()
                .totalCustomers(
                        customerRepository.count())

                .totalLoans(
                        loanRepository.count())

                .activeLoans(
                        loanRepository.countByLoanStatus(
                                LoanAccountStatus.ACTIVE))

                .closedLoans(
                        loanRepository.countByLoanStatus(
                                LoanAccountStatus.CLOSED))

                .totalPenalties(
                        penaltyRepository.count())

                .totalEmis(
                        emiRepository.count())

                .build();
    }
    @Override
    public RoleDashboardDTO getRoleDashboard(
            String role) {

        if ("ADMIN".equalsIgnoreCase(role)) {

            return RoleDashboardDTO.builder()
                    .role("ADMIN")
                    .totalCustomers(
                            customerRepository.count())
                    .totalLoans(
                            loanRepository.count())
                    .totalPayments(
                            paymentRepository.count())
                    .recoveryCases(
                            recoveryRepository.count())
                    .build();
        }

        if ("MANAGER".equalsIgnoreCase(role)) {

            return RoleDashboardDTO.builder()
                    .role("MANAGER")
                    .activeLoans(
                            loanRepository.countByLoanStatus(
                                    com.financepro.financepro.enums.LoanAccountStatus.ACTIVE))
                    .closedLoans(
                            loanRepository.countByLoanStatus(
                                    com.financepro.financepro.enums.LoanAccountStatus.CLOSED))
                    .build();
        }

        return RoleDashboardDTO.builder()
                .role(role)
                .build();
    }
}