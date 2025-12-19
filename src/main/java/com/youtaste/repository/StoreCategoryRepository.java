package com.youtaste.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.youtaste.domain.entity.StoreCategoryEntity;

public interface StoreCategoryRepository extends JpaRepository<StoreCategoryEntity, Integer>{
	// 기본적으로 findAll(), findById(), save(), deleteById() 등이 자동으로 제공
}
