package com.youtaste.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.youtaste.domain.entity.NoticeEntity;
import com.youtaste.domain.entity.StoreEntity;

public interface StoreRepository extends JpaRepository<StoreEntity, Integer>{
	//Days:entity, Integer:pk타입
	
	// save(), findAll(), findById(), deleteById() 등은 이미 상속됨!
}
