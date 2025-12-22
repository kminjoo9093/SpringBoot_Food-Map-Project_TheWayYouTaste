package com.youtaste.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.youtaste.domain.entity.StoreEntity;

public interface StoreDetailRepository extends JpaRepository<StoreEntity, Integer>{
	//맛집 상세정보
	@Query("SELECT DISTINCT s FROM StoreEntity s JOIN FETCH s.storeCat JOIN FETCH s.menuList m WHERE s.bplcSn = :storeId")
	Optional<StoreEntity> selectStoreInfo(@Param("storeId") int storeId);
	
}
