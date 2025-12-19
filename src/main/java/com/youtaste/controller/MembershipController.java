package com.youtaste.controller;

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
}
