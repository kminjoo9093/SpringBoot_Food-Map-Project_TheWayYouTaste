package com.youtaste.service.impl;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.youtaste.domain.entity.MembershipEntity;
import com.youtaste.repository.MembershipRepository;
import com.youtaste.service.MembershipService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional // 중요: 이 클래스의 모든 메서드는 트랜잭션 안에서 실행됩니다.
public class MembershipServiceImpl implements MembershipService {

    private final MembershipRepository membershipRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    /**
     * 회원가입
     */
    @Override
    public void MemberRegister(MembershipEntity member) {
        if (membershipRepository.existsByUserEmlAddr(member.getUserEmlAddr())) {
            throw new IllegalStateException("이미 존재하는 사용자입니다.");
        }

        // 1. 관리자 이메일 권한 설정
        List<String> adminEmails = Arrays.asList(
            "dbswnd0606@naver.com", 
            "rkadnf@naver.com", 
            "djqlk3@gmail.com"
        );
        
        member.setAuthrtYn(adminEmails.contains(member.getUserEmlAddr()) ? "Y" : "N");

        // 2. 가입일 설정 (CHAR 14자리 형식)
        member.setFrstRegDt(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")));
        
        // 3. 비밀번호 암호화
        member.setUserPswd(passwordEncoder.encode(member.getUserPswd()));

        membershipRepository.save(member);
    }
    
    /**
     * 로그인
     */
    @Override
    @Transactional(readOnly = true)
    public MembershipEntity login(String userEmlAddr, String password) {
        MembershipEntity member = membershipRepository.findByUserEmlAddr(userEmlAddr)
            .orElseThrow(() -> new IllegalArgumentException("사용자가 없습니다."));

        if (!passwordEncoder.matches(password, member.getUserPswd())) {
            throw new IllegalArgumentException("비밀번호가 일치하지 않습니다.");
        }

        return member;
    }

    /**
     * 전체 회원 조회
     */
    @Override
    @Transactional(readOnly = true)
    public List<MembershipEntity> findAll() {
        return membershipRepository.findAll();
    }

    /**
     * 회원 삭제 (탈퇴)
     */
    @Override
    public void remove(int userSn) {
        membershipRepository.deleteById(userSn);
    }

    /**
     * 회원 정보 수정 (핵심 로직)
     */
    @Override
    public void modify(MembershipEntity member) {
        // 1. DB에서 기존 회원 정보를 영속성 컨텍스트로 가져옴
        MembershipEntity existingMember = membershipRepository.findById(member.getUserSn())
                .orElseThrow(() -> new IllegalArgumentException("해당 회원을 찾을 수 없습니다. SN: " + member.getUserSn()));

        // 2. 리액트에서 전송된 데이터가 있는 경우에만 기존 정보 교체 (Dirty Checking)
        if (member.getNickname() != null) {
            existingMember.setNickname(member.getNickname());
        }
        
        if (member.getUserNm() != null) {
            existingMember.setUserNm(member.getUserNm());
        }
        
        if (member.getUserMblTelno() != null) {
            existingMember.setUserMblTelno(member.getUserMblTelno());
        }
        
        if (member.getUserEmlAddr() != null) {
            existingMember.setUserEmlAddr(member.getUserEmlAddr());
        }

        // 3. 마지막 수정일자 업데이트 (Entity에서 String으로 바꾼 타입에 맞춰 포맷팅)
     // String 포맷팅 대신 현재 날짜 객체를 바로 주입
        existingMember.setLastMdfcnDt(new java.util.Date());

        // @Transactional이 선언되어 있으므로, 메서드 종료 시 변경 사항이 DB에 자동으로 UPDATE 됩니다.
        // 따라서 별도의 membershipRepository.save() 호출이 필요 없습니다.
    }
}