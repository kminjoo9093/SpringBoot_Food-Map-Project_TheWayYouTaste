package com.youtaste.service;

import java.util.List;


import com.youtaste.domain.entity.MembershipEntity;


public interface MembershipService {
	void MemberRegister(MembershipEntity member);
    MembershipEntity login(String userEmlAddr, String password);
	List<MembershipEntity> findAll();
	void remove(int userSn);
	void modify(MembershipEntity member);
}
