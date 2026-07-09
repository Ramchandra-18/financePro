package com.financepro.financepro.service;

import com.financepro.financepro.dto.LoanApplicationDTO;
import com.financepro.financepro.entity.LoanApplication;

public interface LoanApplicationService {

    LoanApplication applyLoan(LoanApplicationDTO dto);
}