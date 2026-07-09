package com.financepro.financepro.service;

import java.util.List;

import com.financepro.financepro.entity.EmiSchedule;
import com.financepro.financepro.entity.Loan;

public interface EmiScheduleService {

    void generateEmiSchedule(Loan loan);

    List<EmiSchedule> getLoanEmis(Long loanId);
}