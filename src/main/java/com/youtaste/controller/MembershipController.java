package com.youtaste.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.youtaste.domain.entity.MembershipEntity;
import com.youtaste.service.MembershipService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/membership")
@CrossOrigin(origins = "http://localhost:3000")
public class MembershipController {

    private final MembershipService membershipService;
    
    @GetMapping("/check")
    public List<MembershipEntity> findAllMembers(){
    	return membershipService.findAll();
    }
    
    @DeleteMapping("/delete/{userSn}")
    public ResponseEntity<?> deleteMember(@PathVariable("userSn") int userSn) {
        try {
            membershipService.remove(userSn);
            return ResponseEntity.ok().body("삭제 성공");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("삭제 중 오류 발생: " + e.getMessage());
        }
    }

    // 회원가입
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody MembershipEntity member) {
        membershipService.MemberRegister(member);
        return ResponseEntity.ok("SUCCESS");
    }

    // 로그인
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> param) {

        MembershipEntity member = membershipService.login(
            param.get("userEmlAddr"),
            param.get("password")
        );

        return ResponseEntity.ok(member);
    }
    // 회원 정보 수정
    @PutMapping("/modify/{userSn}")
    public ResponseEntity<?> modify(@PathVariable("userSn") int userSn, @RequestBody MembershipEntity member) {
        try {
            // 경로에 있는 userSn을 엔티티에 세팅 (보안 및 정확성 확인)
            member.setUserSn(userSn);
            membershipService.modify(member);
            return ResponseEntity.ok("SUCCESS");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("수정 중 오류 발생: " + e.getMessage());
        }
    }
}
