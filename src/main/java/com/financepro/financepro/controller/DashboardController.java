package com.financepro.financepro.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.financepro.financepro.dto.DashboardResponse;
import com.financepro.financepro.dto.DashboardSummaryDTO;
import com.financepro.financepro.dto.RoleDashboardDTO;
import com.financepro.financepro.repository.CustomerRepository;
import com.financepro.financepro.repository.LoanRepository;
import com.financepro.financepro.service.DashboardService;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private LoanRepository loanRepository;

    @GetMapping
    public DashboardResponse getDashboard() {

        Long totalCustomers = customerRepository.count();

        Long totalLoans = loanRepository.count();

        DashboardResponse response =
                new DashboardResponse();

        response.setTotalCustomers(totalCustomers);
        response.setTotalLoans(totalLoans);
        response.setTotalLoanAmount(0.0);
        response.setPendingEmis(0L);
        response.setPaidEmis(0L);

        return response;
    }
    @Autowired
    private DashboardService dashboardService;

    @GetMapping("/summary")
    public DashboardSummaryDTO getSummary() {

        return dashboardService.getSummary();
    }
    @GetMapping("/role/{role}")
    public RoleDashboardDTO getRoleDashboard(
            @PathVariable String role) {

        return dashboardService
                .getRoleDashboard(role);
    }
}