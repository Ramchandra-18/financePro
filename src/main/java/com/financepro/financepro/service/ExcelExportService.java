package com.financepro.financepro.service;

public interface ExcelExportService {

    byte[] exportCustomers();

    byte[] exportLoans();

    byte[] exportPayments();

    byte[] exportRecoveryCases();
    
}