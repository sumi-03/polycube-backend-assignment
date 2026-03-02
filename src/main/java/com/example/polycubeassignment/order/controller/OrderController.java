package com.example.polycubeassignment.order.controller;

import com.example.polycubeassignment.order.dto.CreateOrderRequest;
import com.example.polycubeassignment.order.dto.OrderResponse;
import com.example.polycubeassignment.order.entity.Order;
import com.example.polycubeassignment.order.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "주문", description = "주문 관련 API")
@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @Operation(summary = "주문 생성", description = "새로운 주문을 생성합니다.")
    @PostMapping
    public OrderResponse createOrder(@RequestBody CreateOrderRequest request) {
        Order order = orderService.create(
                request.getMemberId(),
                request.getProductName(),
                request.getProductPrice()
        );
        return new OrderResponse(order);
    }

    @Operation(summary = "주문 단건 조회", description = "주문 ID로 주문 정보를 조회합니다.")
    @GetMapping("/{orderId}")
    public OrderResponse getOrder(@PathVariable Long orderId) {
        return new OrderResponse(orderService.findById(orderId));
    }

    @Operation(summary = "주문 전체 조회", description = "모든 주문을 조회합니다.")
    @GetMapping
    public List<OrderResponse> getOrders() {
        return orderService.findAll()
                .stream()
                .map(OrderResponse::new)
                .toList();
    }

    @Operation(summary = "주문 단건 취소", description = "주문 ID로 주문을 취소합니다.")
    @PatchMapping("/{orderId}/cancel")
    public OrderResponse cancel(@PathVariable Long orderId) {
        return new OrderResponse(orderService.cancel(orderId));
    }
}
