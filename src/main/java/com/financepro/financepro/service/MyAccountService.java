package com.financepro.financepro.service;

import java.util.List;

import com.financepro.financepro.entity.*;

public interface MyAccountService {

    List<Loan> getMyLoans(String email);

    List<EmiSchedule> getMyEmis(String email);

    List<Payment> getMyPayments(String email);

    List<Notification> getMyNotifications(
            String email);
}