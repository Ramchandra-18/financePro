package com.financepro.financepro.dto;

import lombok.Data;

@Data
public class RecoveryRequest {

    private Long loanId;

    private Long agentId;

    private String remarks;
}