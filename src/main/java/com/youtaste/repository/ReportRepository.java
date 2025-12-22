package com.youtaste.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.youtaste.domain.entity.ReportEntity;

public interface ReportRepository extends JpaRepository<ReportEntity, Integer>{
	//Days:entity, Integer:pk타입
	
	// save(), findAll(), findById(), deleteById() 등은 이미 상속됨!
}
