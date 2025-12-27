package com.youtaste.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.youtaste.domain.entity.ReviewEntity;
public interface ReviewRepository extends JpaRepository<ReviewEntity, Integer> {
	@Query(value = "SELECT * FROM REVIEW WHERE BPLC_SN = :bplcSn ORDER BY EVL_SN DESC", nativeQuery = true)
    List<ReviewEntity> findByBplcSnOrderByEvlSnDesc(@Param("bplcSn") int bplcSn);

	@Query("SELECT AVG(r.evlScr) FROM ReviewEntity r WHERE r.bplcSn = :bplcSn")
	Double getAverageRatingByBplcSn(@Param("bplcSn") int bplcSn);
}
