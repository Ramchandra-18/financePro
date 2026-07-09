package com.financepro.financepro.service;

import java.util.List;

import com.financepro.financepro.entity.Penalty;

public interface PenaltyService {

    Penalty createPenalty(Long emiId);

    List<Penalty> getAllPenalties();

    List<Penalty> getLoanPenalties(Long loanId);
    void generateAutomaticPenalties();
}