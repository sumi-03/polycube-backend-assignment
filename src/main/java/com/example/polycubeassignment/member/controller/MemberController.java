package com.example.polycubeassignment.member.controller;

import com.example.polycubeassignment.member.dto.CreateMemberRequest;
import com.example.polycubeassignment.member.dto.MemberResponse;
import com.example.polycubeassignment.member.entity.Member;
import com.example.polycubeassignment.member.entity.MemberGrade;
import com.example.polycubeassignment.member.service.MemberService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "회원", description = "회원 관련 API")
@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @Operation(
            summary = "회원 생성",
            description = "새로운 회원을 생성합니다."
    )
    @PostMapping("")
    public MemberResponse createMember(@RequestBody CreateMemberRequest request) {
        Member member = memberService.create(
                request.getName(),
                request.getPhoneNumber(),
                request.getGrade()
        );
        return new MemberResponse(member);
    }

    @Operation(summary = "회원 단건 조회", description = "회원 ID로 회원 정보를 조회합니다.")
    @GetMapping("/{memberId}")
    public MemberResponse getMember(@PathVariable Long memberId) {
        return new MemberResponse(memberService.findById(memberId));
    }

    @Operation(summary = "회원 전체 조회", description = "모든 회원을 조회합니다.")
    @GetMapping
    public List<MemberResponse> getMembers() {
        return memberService.findAll()
                .stream()
                .map(MemberResponse::new)
                .toList();
    }

    @Operation(summary = "회원 등급 변경", description = "회원의 등급을 변경합니다.")
    @PatchMapping("/{memberId}/grade")
    public MemberResponse changeGrade(
            @PathVariable Long memberId,
            @RequestParam("grade") String grade
    ) {
        return new MemberResponse(
                memberService.changeGrade(memberId, Enum.valueOf(MemberGrade.class, grade))
        );
    }
}
