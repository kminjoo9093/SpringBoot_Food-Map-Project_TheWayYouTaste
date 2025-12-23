package com.youtaste.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.youtaste.domain.dto.SearchStoreDTO;
import com.youtaste.domain.entity.StoreEntity;

public interface StoreRepository extends JpaRepository<StoreEntity, Integer>{
	Optional<StoreEntity> findByBrno(String brno);
	List<StoreEntity> findByBplcNmContaining(String name);
}
