package com.example.polycubeassignment.payment.dto;

import com.example.polycubeassignment.payment.entity.PaymentMethod;
import lombok.Getter;

@Getter
public class ChangePaymentMethodRequest {
    private PaymentMethod paymentMethod;
}
