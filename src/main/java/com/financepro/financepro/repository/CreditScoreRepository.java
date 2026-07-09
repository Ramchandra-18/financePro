package com.financepro.financepro.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.financepro.financepro.entity.CreditScore;

public interface CreditScoreRepository
        extends JpaRepository<CreditScore, Long> {

    Optional<CreditScore>
    findByLoanApplicationLoanApplicationId(Long loanId);
    
}