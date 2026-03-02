package com.example.polycubeassignment.payment.service;

import com.example.polycubeassignment.member.entity.MemberGrade;
import org.springframework.stereotype.Component;

@Component
public class PaymentAmountCalculator {

    public int calculate(int originAmount, MemberGrade grade) {
        int afterGrade = grade.applyDiscount(originAmount);
        return Math.max(0, afterGrade);
    }
}
