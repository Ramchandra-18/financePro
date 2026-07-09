package com.financepro.financepro.service;

import java.util.List;

import com.financepro.financepro.dto.CustomerDTO;
import com.financepro.financepro.entity.Customer;
import com.financepro.financepro.entity.Loan;

public interface CustomerService {

    Customer createCustomer(CustomerDTO customerDTO);

    List<Customer> searchByOccupation(
            String occupation);

    List<Customer> searchByIncome(
            Double income);

    List<Customer> searchByEmployer(
            String employer);
    List<Customer> filterCustomers(
            String occupation,
            Double income,
            String employer);
    List<Loan> getMyLoans(String email);
    Customer verifyKyc(Long customerId);

    Customer rejectKyc(Long customerId);
   
}