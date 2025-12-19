package com.youtaste.service.impl;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.youtaste.domain.entity.MembershipEntity;
import com.youtaste.repository.MembershipRepository;
import com.youtaste.service.MembershipService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class MembershipServiceImpl implements MembershipService {

	private final MembershipRepository membershipRepository;
	private final BCryptPasswordEncoder passwordEncoder;

	@Override
	public void MemberRegister(MembershipEntity member) {
		if (membershipRepository.existsByUserEmlAddr(member.getUserEmlAddr())) {
            throw new IllegalStateException("이미 존재하는 사용자입니다.");
        }
		// 1. 관리자 이메일 리스트 정의
	    List<String> adminEmails = Arrays.asList(
	        "dbswnd0606@naver.com", 
	        "rkadnf@naver.com", 
	        "djqlk3@gmail.com"
	    );
	    // 2. 가입하려는 이메일이 리스트에 포함되어 있는지 확인
	    if (adminEmails.contains(member.getUserEmlAddr())) {
	        member.setAuthrtYn("Y");
	    } else {
	        member.setAuthrtYn("N");
	    }
        member.setFrstRegDt(
            LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyyMMddHHmmss")
            )
        );
        
        String encodedPassword = passwordEncoder.encode(member.getUserPswd());
        member.setUserPswd(encodedPassword);

        membershipRepository.save(member);
	}
	
	@Override
    @Transactional(readOnly = true)
    public MembershipEntity login(String userEmlAddr, String password) {

        MembershipEntity member = membershipRepository.findByUserEmlAddr(userEmlAddr)
            .orElseThrow(() -> new IllegalArgumentException("사용자가 없습니다."));

        // 비밀번호 평문 비교
        if (!passwordEncoder.matches(password, member.getUserPswd())) {
            throw new IllegalArgumentException("비밀번호가 일치하지 않습니다.");
        }

        return member;
    }

	@Override
	public List<MembershipEntity> findAll() {
		return membershipRepository.findAll();
	}

	@Override
	public void remove(int userSn) {
		membershipRepository.deleteById(userSn);
	}

	

}
