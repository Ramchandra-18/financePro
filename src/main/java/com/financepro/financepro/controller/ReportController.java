package com.financepro.financepro.controller;

import java.util.List;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import com.financepro.financepro.dto.ReportSummaryDTO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.financepro.financepro.dto.report.*;
import com.financepro.financepro.service.ExcelExportService;
import com.financepro.financepro.service.ReportService;

@RestController
@RequestMapping("/reports")
public class ReportController {

    @Autowired
    private ReportService reportService;
    @Autowired
    private ExcelExportService excelService;

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/loans")
    public List<LoanReportDTO> getLoanReport() {
        return reportService.getLoanReport();
    }

    @GetMapping("/customers")
    public List<CustomerReportDTO> getCustomerReport() {
        return reportService.getCustomerReport();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/payments")
    public List<PaymentReportDTO> getPaymentReport() {
        return reportService.getPaymentReport();
    }
    @GetMapping("/summary")
    public ReportSummaryDTO getSummary() {

        return reportService.getSummary();
    }
    @GetMapping("/export/customers")
    public ResponseEntity<byte[]> exportCustomers() {

        return ResponseEntity.ok()

                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=Customers.xlsx")

                .contentType(
                        MediaType.APPLICATION_OCTET_STREAM)

                .body(
                        excelService.exportCustomers());
    }
    @GetMapping("/export/loans")
    public ResponseEntity<byte[]> exportLoans() {

        return ResponseEntity.ok()

                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=Loans.xlsx")

                .contentType(
                        MediaType.APPLICATION_OCTET_STREAM)

                .body(
                        excelService.exportLoans());
    }
    @GetMapping("/export/payments")
    public ResponseEntity<byte[]> exportPayments() {

        return ResponseEntity.ok()

                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=Payments.xlsx")

                .contentType(
                        MediaType.APPLICATION_OCTET_STREAM)

                .body(
                        excelService.exportPayments());
    }
    @GetMapping("/export/recovery")
    public ResponseEntity<byte[]> exportRecovery() {

        return ResponseEntity.ok()

                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=Recovery.xlsx")

                .contentType(
                        MediaType.APPLICATION_OCTET_STREAM)

                .body(
                        excelService.exportRecoveryCases());
    }
}