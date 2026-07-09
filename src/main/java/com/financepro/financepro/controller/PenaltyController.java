package com.financepro.financepro.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.financepro.financepro.entity.Penalty;
import com.financepro.financepro.service.PenaltyService;

@RestController
@RequestMapping("/penalties")
public class PenaltyController {

    @Autowired
    private PenaltyService penaltyService;

    @PostMapping("/{emiId}")
    public Penalty createPenalty(
            @PathVariable Long emiId) {

        return penaltyService.createPenalty(
                emiId);
    }

    @GetMapping
    public List<Penalty> getAllPenalties() {

        return penaltyService.getAllPenalties();
    }

    @GetMapping("/loan/{loanId}")
    public List<Penalty> getLoanPenalties(
            @PathVariable Long loanId) {

        return penaltyService
                .getLoanPenalties(loanId);
    }
}