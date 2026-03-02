package com.example.polycubeassignment.payment.entity;

import com.example.polycubeassignment.member.entity.Member;
import com.example.polycubeassignment.order.entity.Order;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "payments",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_payments_order_id", columnNames = "order_id")
        }
)
@Getter
@NoArgsConstructor
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentMethod paymentMethod;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus paymentStatus;

    @Column(nullable = false)
    private String productName;

    @Column(nullable = false)
    private Integer productPrice;

    private Integer finalPrice; // 결제 완료 시점에 확정

    private LocalDateTime payTime;

    public Payment(Order order, Member member, PaymentMethod paymentMethod) {
        this.order = order;
        this.member = member;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = PaymentStatus.READY;

        // 주문 스냅샷
        this.productName = order.getProductName();
        this.productPrice = order.getProductPrice();
    }

    public void markProcessing() {
        this.paymentStatus = PaymentStatus.PROCESSING;
    }

    public void markPaid(int finalPrice) {
        this.finalPrice = finalPrice;
        this.paymentStatus = PaymentStatus.PAID;
        this.payTime = LocalDateTime.now();
    }

    public void markFailed() {
        this.paymentStatus = PaymentStatus.FAILED;
    }

    public void changePaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
}
