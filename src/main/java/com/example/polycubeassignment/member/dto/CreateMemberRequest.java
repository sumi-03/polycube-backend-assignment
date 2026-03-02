package com.example.polycubeassignment.member.dto;

import com.example.polycubeassignment.member.entity.MemberGrade;
import lombok.Getter;

@Getter
public class CreateMemberRequest {
    private String name;
    private String phoneNumber;
    private MemberGrade grade;
}
