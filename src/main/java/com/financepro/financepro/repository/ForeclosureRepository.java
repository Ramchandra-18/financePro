package com.financepro.financepro.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.financepro.financepro.entity.Foreclosure;

public interface ForeclosureRepository
        extends JpaRepository<Foreclosure, Long> {

    Optional<Foreclosure> findByLoanLoanId(Long loanId);
}