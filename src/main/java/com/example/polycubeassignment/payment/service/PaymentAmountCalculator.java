package com.example.polycubeassignment.payment.service;

import com.example.polycubeassignment.member.entity.MemberGrade;
import com.example.polycubeassignment.payment.entity.PaymentMethod;
import org.springframework.stereotype.Component;

@Component
public class PaymentAmountCalculator {

    public int calculate(int originAmount, MemberGrade grade, PaymentMethod method) {
        int afterGrade = grade.applyDiscount(originAmount);
        int finalAmount = method.applyDiscount(afterGrade);
        return Math.max(0, finalAmount);
    }
}
