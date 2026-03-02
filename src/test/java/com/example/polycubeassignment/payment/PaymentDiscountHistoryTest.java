package com.example.polycubeassignment.payment;

import com.example.polycubeassignment.member.entity.Member;
import com.example.polycubeassignment.member.entity.MemberGrade;
import com.example.polycubeassignment.member.repository.MemberRepository;
import com.example.polycubeassignment.order.entity.Order;
import com.example.polycubeassignment.order.repository.OrderRepository;
import com.example.polycubeassignment.payment.entity.Payment;
import com.example.polycubeassignment.payment.entity.PaymentMethod;
import com.example.polycubeassignment.payment.repository.PaymentDiscountHistoryRepository;
import com.example.polycubeassignment.payment.service.PaymentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class PaymentDiscountHistoryTest {

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private PaymentDiscountHistoryRepository historyRepository;

    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Test
    void discount_history_is_saved_and_kept_after_payment() {
        // given: 회원 생성
        Member member = new Member("김네모", "010-1234-5678", MemberGrade.NORMAL);
        memberRepository.save(member);

        // given: 주문 생성
        Order order = new Order(member, "상품1", 10000);
        orderRepository.save(order);

        // given: 결제 생성
        Payment payment = paymentService.create(order.getId(), PaymentMethod.POINT);

        // when: 결제 완료
        paymentService.pay(payment.getId());

        // then: 할인 이력 저장됨
        assertThat(historyRepository.findAll()).isNotEmpty();

        // when: 결제 이후 회원 등급 변경
        member.changeGrade(MemberGrade.VIP);
        memberRepository.save(member);

        // then: 과거 결제 할인 이력은 유지됨
        assertThat(historyRepository.findAll()).isNotEmpty();
    }
}
