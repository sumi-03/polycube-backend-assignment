package com.example.polycubeassignment.payment.dto;

import com.example.polycubeassignment.payment.entity.Payment;
import com.example.polycubeassignment.payment.entity.PaymentMethod;
import com.example.polycubeassignment.payment.entity.PaymentStatus;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class PaymentResponse {

    private Long paymentId;
    private Long orderId;

    private PaymentMethod paymentMethod;
    private PaymentStatus paymentStatus;

    private String productName;
    private Integer productPrice;

    private Integer finalPrice;
    private LocalDateTime payTime;

    public PaymentResponse(Payment payment) {
        this.paymentId = payment.getId();
        this.orderId = payment.getOrder().getId();
        this.paymentMethod = payment.getPaymentMethod();
        this.paymentStatus = payment.getPaymentStatus();
        this.productName = payment.getProductName();
        this.productPrice = payment.getProductPrice();
        this.finalPrice = payment.getFinalPrice();
        this.payTime = payment.getPayTime();
    }
}
