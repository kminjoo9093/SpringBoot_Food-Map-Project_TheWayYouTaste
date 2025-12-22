package com.youtaste.service.impl;

import com.youtaste.domain.entity.ReviewLikeEntity;
import com.youtaste.domain.entity.ReviewLikeId;
import com.youtaste.repository.ReviewLikeRepository;
import com.youtaste.service.ReviewLikeService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReviewLikeServiceImpl implements ReviewLikeService {

    private final ReviewLikeRepository reviewLikeRepository;

    @Autowired
    public ReviewLikeServiceImpl(ReviewLikeRepository reviewLikeRepository) {
        this.reviewLikeRepository = reviewLikeRepository;
    }

    @Override
    @Transactional // 좋아요 토글 시 DB 변경이 일어나므로 트랜잭션 처리가 권장됩니다.
    public void toggleLike(int evlSn, int userSn) {
        ReviewLikeId id = new ReviewLikeId(evlSn, userSn);

        // existsById는 기본 제공 메서드로, 복합키 객체를 전달하면 됩니다.
        boolean exists = reviewLikeRepository.existsById(id);

        if (exists) {
            reviewLikeRepository.deleteById(id);
        } else {
            ReviewLikeEntity like = ReviewLikeEntity.builder()
                    .id(id)
                    .build();
            reviewLikeRepository.save(like);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public long getLikeCount(int evlSn) {
        // Repository에서 수정된 메서드 이름 호출
        return reviewLikeRepository.countByIdEvlSn(evlSn);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isLiked(int evlSn, int userSn) {
        // [수정 포인트] Repository에서 수정된 메서드명(Id를 거쳐가는 경로) 호출
        return reviewLikeRepository.existsByIdEvlSnAndIdUserSn(evlSn, userSn);
    }
}