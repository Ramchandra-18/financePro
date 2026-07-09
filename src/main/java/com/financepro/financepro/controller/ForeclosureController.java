package com.financepro.financepro.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.financepro.financepro.entity.Foreclosure;
import com.financepro.financepro.service.ForeclosureService;

@RestController
@RequestMapping("/foreclosure")
public class ForeclosureController {

    @Autowired
    private ForeclosureService foreclosureService;

    @PostMapping("/{loanId}")
    public Foreclosure calculate(
            @PathVariable Long loanId) {

        return foreclosureService
                .calculateForeclosure(
                        loanId);
    }

    @GetMapping
    public List<Foreclosure> getAll() {

        return foreclosureService
                .getAllForeclosures();
    }

    @GetMapping("/{loanId}")
    public Foreclosure getByLoan(
            @PathVariable Long loanId) {

        return foreclosureService
                .getForeclosureByLoan(
                        loanId);
    }
}