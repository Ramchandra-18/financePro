package com.financepro.financepro.serviceimpl;

import com.financepro.financepro.dto.CustomerDTO;
import com.financepro.financepro.enums.KycStatus;
import com.financepro.financepro.exception.CustomerNotFoundException;
import com.financepro.financepro.entity.Customer;
import com.financepro.financepro.entity.Loan;
import com.financepro.financepro.entity.User;
import com.financepro.financepro.repository.CustomerRepository;
import com.financepro.financepro.repository.LoanRepository;
import com.financepro.financepro.repository.UserRepository;
import com.financepro.financepro.service.CustomerService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private LoanRepository loanRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Customer createCustomer(CustomerDTO dto) {

        User user = userRepository.findById(dto.getUserId())
        		.orElseThrow(() ->
                new CustomerNotFoundException("Customer Not Found"));
        Customer customer = Customer.builder()
                .panNumber(dto.getPanNumber())
                .aadhaarNumber(dto.getAadhaarNumber())
                .occupation(dto.getOccupation())
                .employerName(dto.getEmployerName())
                .monthlyIncome(dto.getMonthlyIncome())
                .creditHistoryYears(dto.getCreditHistoryYears())
                .address(dto.getAddress())
                .kycStatus(dto.getKycStatus())
                .user(user)
                .build();

        return customerRepository.save(customer);
    }
    @Override
    public List<Customer> searchByOccupation(
            String occupation) {

        return customerRepository
                .findByOccupationIgnoreCase(
                        occupation);
    }

    @Override
    public List<Customer> searchByIncome(
            Double income) {

        return customerRepository
                .findByMonthlyIncomeGreaterThanEqual(
                        income);
    }

    @Override
    public List<Customer> searchByEmployer(
            String employer) {

        return customerRepository
                .findByEmployerNameContainingIgnoreCase(
                        employer);
    }
    @Override
    public List<Customer> filterCustomers(
            String occupation,
            Double income,
            String employer) {

        return customerRepository
                .findByOccupationIgnoreCaseAndMonthlyIncomeGreaterThanEqualAndEmployerNameContainingIgnoreCase(
                        occupation,
                        income,
                        employer);
    }
    @Override
    public List<Loan> getMyLoans(
            String email) {

        return loanRepository
                .findByLoanApplicationCustomerUserEmail(
                        email);
    }
    @Override
    public Customer verifyKyc(Long customerId) {

        Customer customer =
                customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Customer Not Found"));

        customer.setKycStatus(
                KycStatus.VERIFIED);

        return customerRepository.save(customer);
    }

    @Override
    public Customer rejectKyc(Long customerId) {

        Customer customer =
                customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Customer Not Found"));

        customer.setKycStatus(
                KycStatus.REJECTED);

        return customerRepository.save(customer);
    }
}