package com.example.polycubeassignment.order.entity;

import com.example.polycubeassignment.member.entity.Member;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
@Getter
@NoArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @Column(nullable = false)
    private String productName;

    @Column(nullable = false)
    private Integer productPrice;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    public Order(Member member, String productName, Integer productPrice) {
        this.member = member;
        this.productName = productName;
        this.productPrice = productPrice;
        this.status = OrderStatus.CREATED;
        this.createdAt = LocalDateTime.now();
    }

    public void cancel() {
        if (this.status == OrderStatus.PAID) {
            throw new IllegalArgumentException("결제 완료된 주문은 취소할 수 없습니다.");
        }
        this.status = OrderStatus.CANCELED;
    }

    public void markPaid() {
        if (this.status == OrderStatus.CANCELED) {
            throw new IllegalArgumentException("취소된 주문은 결제할 수 없습니다.");
        }
        this.status = OrderStatus.PAID;
    }

    public boolean isCanceled() {
        return this.status == OrderStatus.CANCELED;
    }
}
