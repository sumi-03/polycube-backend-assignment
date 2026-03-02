package com.example.polycubeassignment.member.service;

import com.example.polycubeassignment.member.entity.Member;
import com.example.polycubeassignment.member.entity.MemberGrade;
import com.example.polycubeassignment.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MemberService {

    private final MemberRepository memberRepository;

    public Member create(String name, String phoneNumber, MemberGrade grade) {
        Member member = new Member(name, phoneNumber, grade);
        return memberRepository.save(member);
    }

    public Member findById(Long memberId) {
        return memberRepository.findById(memberId)
                .orElseThrow(() -> new IllegalArgumentException("회원이 존재하지 않습니다."));
    }

    public Member changeGrade(Long memberId, MemberGrade grade) {
        Member member = findById(memberId);
        member.changeGrade(grade);
        return member;
    }

    public List<Member> findAll() {
        return memberRepository.findAll();
    }
}
