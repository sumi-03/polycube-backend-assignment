package com.example.polycubeassignment.order.dto;

import com.example.polycubeassignment.order.entity.Order;
import com.example.polycubeassignment.order.entity.OrderStatus;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class OrderResponse {

    private Long orderId;
    private Long memberId;
    private String productName;
    private Integer productPrice;
    private OrderStatus status;
    private LocalDateTime createdAt;

    public OrderResponse(Order order) {
        this.orderId = order.getId();
        this.memberId = order.getMember().getId();
        this.productName = order.getProductName();
        this.productPrice = order.getProductPrice();
        this.status = order.getStatus();
        this.createdAt = order.getCreatedAt();
    }
}
