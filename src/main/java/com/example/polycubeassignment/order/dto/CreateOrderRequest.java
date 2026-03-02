package com.example.polycubeassignment.order.dto;

import lombok.Getter;

@Getter
public class CreateOrderRequest {
    private Long memberId;
    private String productName;
    private Integer productPrice;
}
