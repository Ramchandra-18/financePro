package com.financepro.financepro.repository;


import com.financepro.financepro.entity.LoanApplication;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanApplicationRepository
        extends JpaRepository<LoanApplication, Long> {
	
}