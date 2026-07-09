package com.financepro.financepro.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


import com.financepro.financepro.entity.Loan;
import com.financepro.financepro.enums.LoanAccountStatus;

public interface LoanRepository
        extends JpaRepository<Loan, Long> {

  

    List<Loan> findByLoanStatus(
            LoanAccountStatus loanStatus);

  

    List<Loan> findByApprovedAmountGreaterThanEqual(
            Double amount);

    List<Loan> findByApprovedAmountLessThanEqual(
            Double amount);

    List<Loan> findByLoanApplicationCustomerUserEmail(
            String email);
    List<Loan> findByLoanApplicationCustomerCustomerId(
            Long customerId);
    long count();
    @Query("""
    		SELECT COALESCE(SUM(l.approvedAmount),0)
    		FROM Loan l
    		""")
    		Double getTotalLoanAmount();

    		@Query("""
    		SELECT COALESCE(AVG(l.approvedAmount),0)
    		FROM Loan l
    		""")
    		Double getAverageLoanAmount();

    

    long countByLoanStatus(LoanAccountStatus status);

   
    

    @Query("""
    SELECT COALESCE(SUM(l.approvedAmount),0)
    FROM Loan l
    """)
    Double getTotalRevenue();
    
    long countByLoanApplicationCustomerCustomerIdAndLoanStatus(
            Long customerId,
            LoanAccountStatus status);
    
}