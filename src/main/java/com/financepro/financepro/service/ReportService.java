package com.financepro.financepro.service;

import java.util.List;

import com.financepro.financepro.dto.ReportSummaryDTO;
import com.financepro.financepro.dto.report.*;

public interface ReportService {

    List<LoanReportDTO> getLoanReport();

    List<CustomerReportDTO> getCustomerReport();

    List<PaymentReportDTO> getPaymentReport();

    ReportSummaryDTO getSummary();
}