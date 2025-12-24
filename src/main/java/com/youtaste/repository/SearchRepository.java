package com.youtaste.repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.youtaste.domain.dto.SearchStoreDTO;
import com.youtaste.domain.entity.StoreEntity;

public interface SearchRepository extends JpaRepository<StoreEntity, Integer> {
	
	//맛집 리스트 (시군구 기반)
	@Query("SELECT s FROM StoreEntity s JOIN FETCH s.storeCat scat WHERE s.sggCd LIKE :sggCd%")
	List<StoreEntity> selectStoreListBySgg(@Param("sggCd") String sggCd);
	
	//맛집 리스트 (시도 기반)
	@Query("SELECT s FROM StoreEntity s JOIN FETCH s.storeCat scat WHERE s.stdgCtpvCd = :sidoCd")
	List<StoreEntity> selectStoreListBySido(@Param("sidoCd") String sidoCd);
	
	//맛집 리스트 (동 기반)
	@Query("SELECT s FROM StoreEntity s JOIN FETCH s.storeCat scat WHERE s.stdgCd = :dongCd")
	List<StoreEntity> selectStoreListByDong(@Param("dongCd") String dongCd);
	
	//맛집 리스트 (지도 기반)
	@Query("""
			SELECT s FROM StoreEntity s JOIN FETCH s.storeCat scat 
				WHERE s.lat BETWEEN :swMinLat AND :neMaxLat
				AND s.lot BETWEEN :swMinLng AND :neMaxLng
				""")
	List<StoreEntity> selectStoreListByPosition(
											@Param("swMinLat") BigDecimal swMinLat,
											@Param("neMaxLat") BigDecimal neMaxLat,
											@Param("swMinLng") BigDecimal swMinLng,
											@Param("neMaxLng") BigDecimal neMaxLng
										);
	
	//맛집 리스트 (전국)
	@Query("SELECT s FROM StoreEntity s JOIN FETCH s.storeCat scat")
	List<StoreEntity> selectAllStoreList();

	@Query("SELECT r.bplcSn, COUNT(r) FROM ReviewEntity r WHERE r.bplcSn IN :snList GROUP BY r.bplcSn")
    List<Object[]> countReviewsBySnList(@Param("snList") List<Integer> snList);
}


