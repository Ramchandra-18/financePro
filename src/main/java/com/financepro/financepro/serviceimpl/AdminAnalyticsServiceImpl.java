package com.financepro.financepro.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.financepro.financepro.dto.*;
import com.financepro.financepro.enums.LoanAccountStatus;
import com.financepro.financepro.repository.*;
import com.financepro.financepro.service.AdminAnalyticsService;

@Service
public class AdminAnalyticsServiceImpl implements AdminAnalyticsService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private LoanRepository loanRepository;

    @Autowired
    private LoanApplicationRepository loanApplicationRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private PenaltyRepository penaltyRepository;

    @Autowired
    private RecoveryCaseRepository recoveryCaseRepository;

    @Override
    public DashboardAnalyticsResponse getDashboard() {

        DashboardAnalyticsResponse response =
                new DashboardAnalyticsResponse();

        response.setTotalCustomers(customerRepository.count());

        response.setTotalLoanApplications(
                loanApplicationRepository.count());

        response.setTotalLoans(
                loanRepository.count());

        response.setActiveLoans(
                loanRepository.countByLoanStatus(
                        LoanAccountStatus.ACTIVE));

        response.setClosedLoans(
                loanRepository.countByLoanStatus(
                        LoanAccountStatus.CLOSED));

        response.setTotalLoanAmount(
                loanRepository.getTotalLoanAmount());

        response.setAverageLoanAmount(
                loanRepository.getAverageLoanAmount());

        response.setTotalPayments(
                paymentRepository.getTotalPayments());

        response.setTotalPenalties(
                penaltyRepository.getTotalPenaltyAmount());

        response.setTotalRecoveryCases(
                recoveryCaseRepository.count());

     

        return response;
    }

   


   
}