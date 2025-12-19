package com.youtaste.service;

import java.util.List;
import java.util.Optional;

import com.youtaste.domain.entity.MembershipEntity;
import com.youtaste.domain.entity.NoticeEntity;
import com.youtaste.domain.entity.ReportEntity;


public interface MembershipService {
	void MemberRegister(MembershipEntity member);
    MembershipEntity login(String userEmlAddr, String password);
}
