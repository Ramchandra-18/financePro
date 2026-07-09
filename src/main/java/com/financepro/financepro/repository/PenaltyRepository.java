package com.financepro.financepro.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.financepro.financepro.entity.Penalty;

public interface PenaltyRepository
        extends JpaRepository<Penalty, Long> {

    List<Penalty> findByEmiScheduleLoanLoanId(
            Long loanId);
    Long countByEmiScheduleLoanLoanId(
            Long loanId);
    boolean existsByEmiScheduleEmiId(Long emiId);
    @Query("""
    		SELECT COALESCE(SUM(p.penaltyAmount),0)
    		FROM Penalty p
    		""")
    		Double getTotalPenaltyAmount();
    
}