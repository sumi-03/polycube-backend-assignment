package com.example.polycubeassignment.member.dto;

import com.example.polycubeassignment.member.entity.Member;
import com.example.polycubeassignment.member.entity.MemberGrade;
import lombok.Getter;

@Getter
public class MemberResponse {

    private Long id;
    private String name;
    private String phoneNumber;
    private MemberGrade grade;

    public MemberResponse(Member member) {
        this.id = member.getId();
        this.name = member.getName();
        this.phoneNumber = member.getPhoneNumber();
        this.grade = member.getGrade();
    }
}
