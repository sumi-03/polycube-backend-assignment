package com.example.polycubeassignment.payment.service;

import com.example.polycubeassignment.member.entity.Member;
import com.example.polycubeassignment.member.service.MemberService;
import com.example.polycubeassignment.order.entity.Order;
import com.example.polycubeassignment.order.service.OrderService;
import com.example.polycubeassignment.payment.entity.Payment;
import com.example.polycubeassignment.payment.entity.PaymentDiscountHistory;
import com.example.polycubeassignment.payment.entity.PaymentMethod;
import com.example.polycubeassignment.payment.entity.PaymentStatus;
import com.example.polycubeassignment.payment.repository.PaymentDiscountHistoryRepository;
import com.example.polycubeassignment.payment.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final PaymentDiscountHistoryRepository paymentDiscountHistoryRepository;
    private final OrderService orderService;
    private final MemberService memberService;
    private final PaymentAmountCalculator paymentAmountCalculator;

    // 결제 생성
    public Payment create(Long orderId, PaymentMethod paymentMethod) {
        Order order = orderService.findById(orderId);

        if (order.isCanceled()) {
            throw new IllegalArgumentException("취소된 주문에는 결제를 생성할 수 없습니다.");
        }
        if (paymentRepository.existsByOrderId(orderId)) {
            throw new IllegalArgumentException("이미 결제가 생성된 주문입니다.");
        }

        Member member = order.getMember();
        Payment payment = new Payment(order, member, paymentMethod);

        return paymentRepository.save(payment);
    }

    // 결제 진행 (READY/FAILED만 재시도 허용, PAID면 불가)
    public Payment pay(Long paymentId) {
        Payment payment = findById(paymentId);

        if (payment.getPaymentStatus() == PaymentStatus.PAID) {
            throw new IllegalArgumentException("이미 결제 완료된 결제입니다.");
        }
        if (payment.getPaymentStatus() == PaymentStatus.PROCESSING) {
            throw new IllegalArgumentException("이미 결제가 진행 중입니다.");
        }
        if (payment.getPaymentStatus() != PaymentStatus.READY
                && payment.getPaymentStatus() != PaymentStatus.FAILED) {
            throw new IllegalArgumentException("결제를 진행할 수 없는 상태입니다.");
        }
        if (payment.getOrder().isCanceled()) {
            throw new IllegalArgumentException("취소된 주문은 결제할 수 없습니다.");
        }

        payment.markProcessing();

        try {
            int originAmount = payment.getProductPrice();

            Member payer = payment.getMember();
            PaymentCalculationResult result = paymentAmountCalculator.calculate(
                    originAmount,
                    payer.getGrade(),
                    payment.getPaymentMethod()
            );

            payment.markPaid(result.finalAmount());
            payment.getOrder().markPaid();

            LocalDateTime now = LocalDateTime.now();
            paymentDiscountHistoryRepository.saveAll(
                    result.discounts().stream()
                            .map(d -> PaymentDiscountHistory.builder()
                                    .payment(payment)
                                    .discountType(d.type())
                                    .policyName(d.policyName())
                                    .discountRate(d.discountRate()) // null 가능
                                    .discountAmount(d.discountAmount())
                                    .amountBefore(d.beforeAmount())
                                    .amountAfter(d.afterAmount())
                                    .appliedAt(now)
                                    .build()
                            )
                            .collect(Collectors.toList())
            );

            return payment;

        } catch (RuntimeException e) {
            payment.markFailed();
            throw e;
        }
    }

    public Payment changePaymentMethod(Long paymentId, PaymentMethod newMethod) {
        Payment payment = findById(paymentId);

        if (payment.getPaymentStatus() != PaymentStatus.READY) {
            throw new IllegalArgumentException("결제 수단은 결제 대기 상태에서만 변경할 수 있습니다.");
        }

        payment.changePaymentMethod(newMethod);
        return payment;
    }

    @Transactional(readOnly = true)
    public Payment findById(Long paymentId) {
        return paymentRepository.findById(paymentId)
                .orElseThrow(() -> new IllegalArgumentException("결제 정보가 존재하지 않습니다."));
    }

    @Transactional(readOnly = true)
    public List<Payment> findAll() {
        return paymentRepository.findAll();
    }
}
