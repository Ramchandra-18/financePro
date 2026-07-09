package com.financepro.financepro.dto;

import com.financepro.financepro.enums.KycStatus;
import lombok.Data;

@Data
public class CustomerDTO {

    private String panNumber;

    private String aadhaarNumber;

    private String occupation;

    private String employerName;

    private Double monthlyIncome;

    private Integer creditHistoryYears;

    private String address;

    private KycStatus kycStatus;

    private Long userId;
}