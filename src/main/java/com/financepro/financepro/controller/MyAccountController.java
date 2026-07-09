package com.financepro.financepro.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.financepro.financepro.entity.*;
import com.financepro.financepro.service.MyAccountService;

@RestController
@RequestMapping("/my")
public class MyAccountController {

    @Autowired
    private MyAccountService service;

    @GetMapping("/loans")
    public List<Loan> getMyLoans(
            Authentication authentication) {

        return service.getMyLoans(
                authentication.getName());
    }

    @GetMapping("/emis")
    public List<EmiSchedule> getMyEmis(
            Authentication authentication) {

        return service.getMyEmis(
                authentication.getName());
    }

    @GetMapping("/payments")
    public List<Payment> getMyPayments(
            Authentication authentication) {

        return service.getMyPayments(
                authentication.getName());
    }

    @GetMapping("/notifications")
    public List<Notification> getMyNotifications(
            Authentication authentication) {

        return service.getMyNotifications(
                authentication.getName());
    }
    @GetMapping("/email")
    public String getEmail(
            Authentication authentication) {

        return authentication.getName();
    }
}