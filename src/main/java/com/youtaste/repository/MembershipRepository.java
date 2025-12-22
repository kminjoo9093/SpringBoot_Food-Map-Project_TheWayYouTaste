package com.youtaste.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.youtaste.domain.entity.MembershipEntity;

public interface MembershipRepository extends JpaRepository<MembershipEntity, Integer>{

	boolean existsByUserEmlAddr(String userEmlAddr);
	//Days:entity, Integer:pk타입

	Optional<MembershipEntity> findByUserEmlAddr(String userEmlAddr);
	
	// save(), findAll(), findById(), deleteById() 등은 이미 상속됨!
}
