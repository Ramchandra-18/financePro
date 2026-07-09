package com.financepro.financepro.service;

import java.io.ByteArrayInputStream;

public interface PdfService {

    ByteArrayInputStream generateLoanStatementPdf(
            Long loanId);
}