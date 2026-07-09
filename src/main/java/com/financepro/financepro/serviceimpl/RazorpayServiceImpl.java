package com.financepro.financepro.serviceimpl;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.financepro.financepro.dto.CreateOrderRequest;
import com.financepro.financepro.dto.CreateOrderResponse;
import com.financepro.financepro.service.RazorpayService;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;

@Service
public class RazorpayServiceImpl
        implements RazorpayService {

    @Autowired
    private RazorpayClient razorpayClient;

    @Override
    public CreateOrderResponse createOrder(
            CreateOrderRequest request)
            throws Exception {

        JSONObject orderRequest = new JSONObject();

        orderRequest.put(
                "amount",
                (int) (request.getAmount() * 100));

        orderRequest.put(
                "currency",
                "INR");

        orderRequest.put(
                "receipt",
                "EMI_" + request.getEmiId());

        orderRequest.put(
                "payment_capture",
                1);

        Order order =
                razorpayClient.orders.create(orderRequest);

        return new CreateOrderResponse(

                order.get("id"),

                order.get("currency"),

                order.get("amount"));
    }
}