package com.financepro.financepro.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;


import com.financepro.financepro.entity.Customer;

public interface CustomerRepository
        extends JpaRepository<Customer, Long> {

    List<Customer> findByOccupationIgnoreCase(
            String occupation);

    List<Customer> findByMonthlyIncomeGreaterThanEqual(
            Double income);
    long count();

    List<Customer> findByEmployerNameContainingIgnoreCase(
            String employerName);
    List<Customer> findByOccupationIgnoreCaseAndMonthlyIncomeGreaterThanEqualAndEmployerNameContainingIgnoreCase(
            String occupation,
            Double income,
            String employer);
    Optional<Customer> findByPanNumber(String panNumber);

    Optional<Customer> findByAadhaarNumber(String aadhaarNumber);
    boolean existsByPanNumberAndCustomerIdNot(
            String panNumber,
            Long customerId);

    boolean existsByAadhaarNumberAndCustomerIdNot(
            String aadhaarNumber,
            Long customerId);

    Optional<Customer> findByCustomerId(
            Long customerId);
}