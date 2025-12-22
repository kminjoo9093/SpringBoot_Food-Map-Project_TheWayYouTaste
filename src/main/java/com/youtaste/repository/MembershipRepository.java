package com.youtaste.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.youtaste.domain.entity.MembershipEntity;

public interface MembershipRepository extends JpaRepository<MembershipEntity, Integer>{

	boolean existsByUserEmlAddr(String userEmlAddr);

	Optional<MembershipEntity> findByUserEmlAddr(String userEmlAddr);

	@Query("SELECT m.nickname FROM MembershipEntity m WHERE m.userSn = :userSn")
    Optional<String> findNicknameByUserSn(@Param("userSn") int userSn);
	
}
