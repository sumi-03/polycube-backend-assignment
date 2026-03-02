package com.example.polycubeassignment.payment.controller;

import com.example.polycubeassignment.payment.dto.ChangePaymentMethodRequest;
import com.example.polycubeassignment.payment.dto.CreatePaymentRequest;
import com.example.polycubeassignment.payment.dto.PaymentResponse;
import com.example.polycubeassignment.payment.entity.Payment;
import com.example.polycubeassignment.payment.service.PaymentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "결제", description = "결제 관련 API")
@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @Operation(summary = "결제 생성", description = "주문 기반으로 결제를 생성(READY)합니다.")
    @PostMapping
    public PaymentResponse create(@RequestBody CreatePaymentRequest request) {
        Payment payment = paymentService.create(request.getOrderId(), request.getPaymentMethod());
        return new PaymentResponse(payment);
    }

    @Operation(summary = "결제 진행", description = "등급 할인/결제수단 할인 체크 후 최종 결제 금액을 계산하고 결제를 완료(PAID) 처리합니다.")
    @PostMapping("/{paymentId}/pay")
    public PaymentResponse pay(@PathVariable Long paymentId) {
        Payment payment = paymentService.pay(paymentId);
        return new PaymentResponse(payment);
    }

    @Operation(summary = "결제 단건 조회", description = "결제 ID로 결제 정보를 조회합니다.")
    @GetMapping("/{paymentId}")
    public PaymentResponse get(@PathVariable Long paymentId) {
        return new PaymentResponse(paymentService.findById(paymentId));
    }

    @Operation(summary = "결제 전체 조회", description = "모든 결제 정보를 조회합니다.")
    @GetMapping
    public List<PaymentResponse> getAll() {
        return paymentService.findAll().stream()
                .map(PaymentResponse::new)
                .toList();
    }

    @Operation(summary = "결제 수단 변경", description = "생성된 결제의 결제 수단을 변경합니다.")
    @PatchMapping("/{paymentId}/method")
    public PaymentResponse changeMethod(
            @PathVariable Long paymentId,
            @RequestBody ChangePaymentMethodRequest request
    ) {
        return new PaymentResponse(
                paymentService.changePaymentMethod(paymentId, request.getPaymentMethod())
        );
    }
}
