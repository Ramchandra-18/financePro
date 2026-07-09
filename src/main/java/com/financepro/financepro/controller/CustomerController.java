package com.financepro.financepro.controller;

import com.financepro.financepro.dto.CustomerDTO;
import com.financepro.financepro.entity.Customer;
import com.financepro.financepro.repository.CustomerRepository;
import com.financepro.financepro.service.CustomerService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PreAuthorize("hasRole('OFFICER')")
    @PostMapping
    public Customer createCustomer(
            @RequestBody CustomerDTO customerDTO) {

        return customerService.createCustomer(customerDTO);
    }
    @Autowired
    private CustomerRepository customerRepository;

    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
    @GetMapping("/search/occupation/{occupation}")
    public List<Customer> searchByOccupation(
            @PathVariable String occupation) {

        return customerService
                .searchByOccupation(
                        occupation);
    }

    @GetMapping("/search/income/{income}")
    public List<Customer> searchByIncome(
            @PathVariable Double income) {

        return customerService
                .searchByIncome(
                        income);
    }

    @GetMapping("/search/employer/{employer}")
    public List<Customer> searchByEmployer(
            @PathVariable String employer) {

        return customerService
                .searchByEmployer(
                        employer);
    }
    @GetMapping("/filter")
    public List<Customer> filterCustomers(

            @RequestParam String occupation,

            @RequestParam Double income,

            @RequestParam String employer) {

        return customerService
                .filterCustomers(
                        occupation,
                        income,
                        employer);
    }
    @PreAuthorize("hasRole('OFFICER')")
    @PutMapping("/kyc/verify/{customerId}")
    public Customer verifyKyc(
            @PathVariable Long customerId) {

        return customerService
                .verifyKyc(customerId);
    }

    @PreAuthorize("hasRole('OFFICER')")
    @PutMapping("/kyc/reject/{customerId}")
    public Customer rejectKyc(
            @PathVariable Long customerId) {

        return customerService
                .rejectKyc(customerId);
    }
}