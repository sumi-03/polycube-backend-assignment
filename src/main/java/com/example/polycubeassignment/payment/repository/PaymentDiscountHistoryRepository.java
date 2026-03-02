package com.example.polycubeassignment.payment.repository;

import com.example.polycubeassignment.payment.entity.PaymentDiscountHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentDiscountHistoryRepository extends JpaRepository<PaymentDiscountHistory, Long> {
}
