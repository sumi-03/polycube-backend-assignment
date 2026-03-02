package com.example.polycubeassignment.order.service;

import com.example.polycubeassignment.member.entity.Member;
import com.example.polycubeassignment.member.service.MemberService;
import com.example.polycubeassignment.order.entity.Order;
import com.example.polycubeassignment.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderService {

    private final OrderRepository orderRepository;
    private final MemberService memberService;

    public Order create(Long memberId, String productName, Integer productPrice) {
        Member member = memberService.findById(memberId);

        Order order = new Order(member, productName, productPrice);
        return orderRepository.save(order);
    }

    public Order cancel(Long orderId) {
        Order order = findById(orderId);
        order.cancel();
        return order;
    }

    @Transactional(readOnly = true)
    public Order findById(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("주문이 존재하지 않습니다."));
    }

    @Transactional(readOnly = true)
    public List<Order> findAll() {
        return orderRepository.findAll();
    }
}
