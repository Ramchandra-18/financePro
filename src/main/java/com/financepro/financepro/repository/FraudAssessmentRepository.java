package com.financepro.financepro.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.financepro.financepro.entity.FraudAssessment;

public interface FraudAssessmentRepository
extends JpaRepository<FraudAssessment, Long> {

Optional<FraudAssessment> findByCustomerCustomerId(Long customerId);

}