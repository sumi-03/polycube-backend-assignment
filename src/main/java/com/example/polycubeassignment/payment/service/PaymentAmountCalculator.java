package com.example.polycubeassignment.payment.service;

import com.example.polycubeassignment.member.entity.MemberGrade;
import com.example.polycubeassignment.payment.entity.DiscountType;
import com.example.polycubeassignment.payment.entity.PaymentMethod;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

import static com.example.polycubeassignment.payment.policy.DiscountPolicyVersion.CURRENT;

@Component
public class PaymentAmountCalculator {

    public PaymentCalculationResult calculate(int originAmount, MemberGrade grade, PaymentMethod method) {
        int amount = originAmount;
        List<DiscountSnapshot> discounts = new ArrayList<>();

        // 1) 등급 할인
        int beforeGrade = amount;
        int afterGrade = grade.applyDiscount(beforeGrade);
        int gradeDiscountAmount = Math.max(0, beforeGrade - afterGrade);

        discounts.add(new DiscountSnapshot(
                DiscountType.GRADE,
                "GRADE_" + grade.name() + "_" + CURRENT,  // 정책명 스냅샷
                rate(beforeGrade, gradeDiscountAmount),  // 자동 계산된 할인율
                gradeDiscountAmount,
                beforeGrade,
                afterGrade
        ));

        amount = afterGrade;

        // 2) 결제수단 할인
        int beforeMethod = amount;
        int afterMethod = method.applyDiscount(beforeMethod);
        int methodDiscountAmount = Math.max(0, beforeMethod - afterMethod);

        discounts.add(new DiscountSnapshot(
                DiscountType.METHOD,
                "METHOD_" + method.name() + "_" + CURRENT,
                rate(beforeMethod, methodDiscountAmount),
                methodDiscountAmount,
                beforeMethod,
                afterMethod
        ));

        amount = afterMethod;

        // 최종 0원 미만 방지
        int finalAmount = Math.max(0, amount);

        return new PaymentCalculationResult(originAmount, finalAmount, discounts);
    }

    private Double rate(int before, int discountAmount) {
        if (before <= 0 || discountAmount <= 0) return null;
        return (double) discountAmount / (double) before;
    }
}
