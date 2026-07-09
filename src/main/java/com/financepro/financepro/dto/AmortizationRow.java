package com.financepro.financepro.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AmortizationRow {

    private Integer emiNumber;

    private Double principal;

    private Double interest;

    private Double balance;
}