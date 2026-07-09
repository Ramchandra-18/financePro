package com.financepro.financepro.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.financepro.financepro.entity.EmiSchedule;
import com.financepro.financepro.entity.Loan;
import com.financepro.financepro.repository.LoanRepository;
import com.financepro.financepro.service.EmiScheduleService;

@RestController
@RequestMapping("/emis")
public class EmiScheduleController {

    @Autowired
    private EmiScheduleService emiService;
    @Autowired
    private LoanRepository loanRepository;

    @GetMapping("/loan/{loanId}")
    public List<EmiSchedule> getLoanEmis(
            @PathVariable Long loanId) {

        return emiService.getLoanEmis(loanId);
    }
    @PostMapping("/generate/{loanId}")
    public String generate(
            @PathVariable Long loanId) {

        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() ->
                        new RuntimeException("Loan Not Found"));

        emiService.generateEmiSchedule(loan);

        return "Generated Successfully";
    }
}