package com.example.polycubeassignment.payment.service;

import java.util.List;

public record PaymentCalculationResult(
        int originAmount,
        int finalAmount,
        List<DiscountSnapshot> discounts
) {}
