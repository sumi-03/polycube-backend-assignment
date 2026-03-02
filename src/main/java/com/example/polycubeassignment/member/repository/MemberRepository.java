package com.example.polycubeassignment.member.repository;

import com.example.polycubeassignment.member.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Long> {
}
