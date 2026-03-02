package com.example.polycubeassignment.payment.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class PaymentDiscountHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 결제 1건에 대해 할인 내역 여러 건
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "payment_id", nullable = false)
    private Payment payment;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DiscountType discountType; // GRADE / METHOD

    @Column(nullable = false)
    private String policyName; // 예: "GRADE_VIP_V1", "METHOD_CREDIT_CARD_V1" (스냅샷)

    @Column
    private Double discountRate;

    @Column(nullable = false)
    private Integer discountAmount; // 할인 금액 (before - after)

    @Column(nullable = false)
    private Integer amountBefore;

    @Column(nullable = false)
    private Integer amountAfter;

    @Column(nullable = false)
    private LocalDateTime appliedAt;
}
