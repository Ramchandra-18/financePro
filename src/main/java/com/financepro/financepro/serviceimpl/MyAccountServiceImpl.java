package com.financepro.financepro.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.financepro.financepro.entity.*;
import com.financepro.financepro.repository.*;
import com.financepro.financepro.service.MyAccountService;

@Service
public class MyAccountServiceImpl
        implements MyAccountService {

    @Autowired
    private LoanRepository loanRepository;

    @Autowired
    private EmiScheduleRepository emiRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private NotificationRepository notificationRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public List<Loan> getMyLoans(
            String email) {

        return loanRepository
                .findByLoanApplicationCustomerUserEmail(
                        email);
    }

    @Override
    public List<EmiSchedule> getMyEmis(
            String email) {

        return emiRepository
                .findByLoanLoanApplicationCustomerUserEmail(
                        email);
    }

    @Override
    public List<Payment> getMyPayments(
            String email) {

        return paymentRepository
                .findByEmiScheduleLoanLoanApplicationCustomerUserEmail(
                        email);
    }

    @Override
    public List<Notification> getMyNotifications(
            String email) {

        User user =
                userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User Not Found"));

        return notificationRepository
                .findByUserUserId(
                        user.getUserId());
    }
}