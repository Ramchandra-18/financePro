package com.financepro.financepro.entity;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "emi_schedules")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmiSchedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long emiId;

    private Integer emiNumber;

    private Double emiAmount;

    private Double principalAmount;

    private Double interestAmount;

    private LocalDate dueDate;

    private boolean paid;

    private LocalDate paidDate;

    @ManyToOne
    @JoinColumn(name = "loan_id")
    private Loan loan;
    @JsonIgnore
    @OneToMany(mappedBy = "emiSchedule")
    private List<Payment> payments;
}