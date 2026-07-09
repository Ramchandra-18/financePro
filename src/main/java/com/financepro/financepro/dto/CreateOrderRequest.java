package com.financepro.financepro.dto;

import lombok.Data;

@Data
public class CreateOrderRequest {

    private Long emiId;

    private Double amount;
}