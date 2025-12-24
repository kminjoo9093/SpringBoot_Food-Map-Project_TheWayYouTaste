package com.youtaste.service;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;

import com.youtaste.domain.entity.MembershipEntity;
import com.youtaste.domain.entity.NoticeEntity;
import com.youtaste.domain.entity.ReportEntity;


public interface MembershipService {
	void MemberRegister(MembershipEntity member);
    MembershipEntity login(String userEmlAddr, String password);
	List<MembershipEntity> findAll();
	void remove(int userSn);
	
	// 추가된 메소드
	void modify(MembershipEntity member);
}
