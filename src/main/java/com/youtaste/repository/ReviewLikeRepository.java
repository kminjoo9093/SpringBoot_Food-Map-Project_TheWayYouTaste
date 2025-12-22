package com.youtaste.repository;

import com.youtaste.domain.entity.ReviewLikeEntity;
import com.youtaste.domain.entity.ReviewLikeId;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReviewLikeRepository extends JpaRepository<ReviewLikeEntity, ReviewLikeId> {

    // 특정 리뷰에 특정 유저가 좋아요 했는지 확인
	boolean existsById(ReviewLikeId id);

    // 특정 리뷰 좋아요 수
	int countByIdEvlSn(int evlSn);

    // 삭제 (토글용)
    void deleteById(ReviewLikeId id);
    
    // 좋아요 중복 확인
    boolean existsByIdEvlSnAndIdUserSn(int evlSn, int userSn);
	
}
