package com.youtaste.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.youtaste.domain.entity.MemberNoticeEntity;

public interface MemberNoticeRepository extends JpaRepository<MemberNoticeEntity, Integer> {
	
	List<MemberNoticeEntity> findByUserSn(Integer userSn);
}
