package com.financepro.financepro.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.financepro.financepro.entity.EmiSchedule;

public interface EmiScheduleRepository
        extends JpaRepository<EmiSchedule, Long> {

    List<EmiSchedule> findByLoanLoanId(Long loanId);
    Long countByPaid(boolean paid);
    Long countByLoanLoanId(Long loanId);

    Long countByLoanLoanIdAndPaid(
            Long loanId,
            boolean paid);

    List<EmiSchedule>
    findByLoanLoanApplicationCustomerUserEmail(
            String email);
}