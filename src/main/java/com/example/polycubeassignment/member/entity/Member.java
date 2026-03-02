package com.example.polycubeassignment.member.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "member")
@Getter
@NoArgsConstructor
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String phoneNumber;

    @Enumerated(EnumType.STRING)
    private MemberGrade grade;

    public Member(String name, String phoneNumber, MemberGrade grade) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.grade = grade;
    }

    public void changeGrade(MemberGrade grade) {
        this.grade = grade;
    }
}
