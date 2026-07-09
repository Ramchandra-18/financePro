package com.financepro.financepro.service;

import com.financepro.financepro.dto.CreateOrderRequest;
import com.financepro.financepro.dto.CreateOrderResponse;

public interface RazorpayService {

    CreateOrderResponse createOrder(
            CreateOrderRequest request)
            throws Exception;
}