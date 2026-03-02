package com.example.polycubeassignment.payment.service;

import com.example.polycubeassignment.member.entity.MemberGrade;
import com.example.polycubeassignment.payment.entity.PaymentMethod;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class PaymentAmountCalculatorTest {

    private final PaymentAmountCalculator calculator = new PaymentAmountCalculator();

    @Test
    void 등급_할인과_결제_수단_할인_중복_적용을_확인한다() {
        // given
        int origin = 10000;

        // when
        PaymentCalculationResult result =
                calculator.calculate(origin, MemberGrade.VIP, PaymentMethod.POINT);

        // then
        assertThat(result.originAmount()).isEqualTo(10000);
        assertThat(result.finalAmount()).isLessThan(10000);   // 할인 적용됨
        assertThat(result.discounts().size()).isEqualTo(2);  // 등급 + 결제수단
    }
}
