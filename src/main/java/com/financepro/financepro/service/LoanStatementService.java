package com.financepro.financepro.service;

import com.financepro.financepro.dto.LoanStatementDTO;

public interface LoanStatementService {

    LoanStatementDTO getStatement(Long loanId);
    byte[] generatePdf(Long loanId);
}