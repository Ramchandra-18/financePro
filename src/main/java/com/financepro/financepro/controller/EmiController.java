package com.financepro.financepro.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.financepro.financepro.entity.EmiSchedule;
import com.financepro.financepro.repository.EmiScheduleRepository;
import com.financepro.financepro.service.EmiService;

@RestController
@RequestMapping("/emi")
public class EmiController {

    @Autowired
    private EmiService emiService;

    @Autowired
    private EmiScheduleRepository emiRepository;

    @PostMapping("/generate/{loanId}")
    public String generate(
            @PathVariable Long loanId) {

        emiService.generateSchedule(loanId);

        return "EMI Schedule Generated";
    }

    @GetMapping
    public List<EmiSchedule> getAllEmis() {

        return emiRepository.findAll();
    }

    @GetMapping("/loan/{loanId}")
    public List<EmiSchedule> getLoanEmis(
            @PathVariable Long loanId) {

        return emiRepository.findByLoanLoanId(
                loanId);
    }
}