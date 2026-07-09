package com.financepro.financepro.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


import com.financepro.financepro.entity.Payment;

public interface PaymentRepository
        extends JpaRepository<Payment, Long> {
	 List<Payment> findByEmiScheduleLoanLoanApplicationCustomerUserEmail(
	            String email);
	 List<Payment> findByEmiScheduleLoanLoanId(
		        Long loanId);

Optional<Payment> findByRazorpayPaymentId(
        String razorpayPaymentId);
@Query("""
SELECT COALESCE(SUM(p.amount),0)
FROM Payment p
WHERE p.paymentStatus='SUCCESS'
""")
Double getTotalPayments();




}