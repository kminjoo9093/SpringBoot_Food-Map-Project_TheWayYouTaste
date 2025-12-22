package com.youtaste.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.youtaste.domain.entity.HistoryEntity;

public interface HistoryRepository extends JpaRepository<HistoryEntity, Integer>{
	//Days:entity, Integer:pk타입
	
	// save(), findAll(), findById(), deleteById() 등은 이미 상속됨!
}
