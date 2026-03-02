package com.example.polycubeassignment.member.entity;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class MemberGradeTest {

    @ParameterizedTest
    @CsvSource({
            "NORMAL, 20000, 20000",
            "VIP,    20000,  19000",
            "VVIP,   20000,  18000"
    })
    void 회원_등급별_할인_금액을_계산한다(MemberGrade grade, int origin, int expected) {
        int result = grade.applyDiscount(origin);
        assertThat(result).isEqualTo(expected);
    }
}
