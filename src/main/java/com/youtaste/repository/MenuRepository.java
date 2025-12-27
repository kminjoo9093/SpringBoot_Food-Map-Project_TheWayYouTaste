package com.youtaste.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.youtaste.domain.entity.MenuEntity;

public interface MenuRepository extends JpaRepository<MenuEntity, Integer>{
	
}
