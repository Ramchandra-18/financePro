package com.financepro.financepro.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.financepro.financepro.entity.CreditScore;
import com.financepro.financepro.repository.CreditScoreRepository;
import com.financepro.financepro.service.CreditScoreService;

@RestController
@RequestMapping("/credit-score")
public class CreditScoreController{

    @Autowired
    private CreditScoreService service;

    @PostMapping("/{loanId}")
    public CreditScore generate(
            @PathVariable Long loanId) {

        return service.generateCreditScore(loanId);
    }
    @Autowired
    private CreditScoreRepository creditScoreRepository;

    @GetMapping
    public List<CreditScore> getAllCreditScores() {
        return creditScoreRepository.findAll();
    }
}