package com.example.polycubeassignment.payment.service;

import com.example.polycubeassignment.payment.entity.DiscountType;

public record DiscountSnapshot(
        DiscountType type,
        String policyName,
        Double discountRate,
        int discountAmount,
        int beforeAmount,
        int afterAmount
) {}
