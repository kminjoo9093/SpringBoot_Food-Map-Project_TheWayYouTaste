package com.youtaste.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.youtaste.domain.entity.StoreEntity;

public interface StoreRepository extends JpaRepository<StoreEntity, Integer>{
	Optional<StoreEntity> findByBrno(String brno);
}
