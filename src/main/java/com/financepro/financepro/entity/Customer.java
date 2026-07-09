package com.financepro.financepro.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;

import com.financepro.financepro.enums.*;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "customers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;

    @Column(unique = true)
    private String panNumber;

    @Column(unique = true)
    private String aadhaarNumber;

    private String occupation;

    private String employerName;

    private Double monthlyIncome;

    private Integer creditHistoryYears;

    private String address;

    @Enumerated(EnumType.STRING)
    private KycStatus kycStatus;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    @OneToMany(mappedBy = "customer")
    @JsonIgnore
    private List<LoanApplication> loanApplications;
}