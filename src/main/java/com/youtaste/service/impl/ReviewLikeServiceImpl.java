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
    @Transactional 
    public void toggleLike(int evlSn, int userSn) {
        ReviewLikeId id = new ReviewLikeId(evlSn, userSn);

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
        return reviewLikeRepository.countByIdEvlSn(evlSn);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isLiked(int evlSn, int userSn) {
        return reviewLikeRepository.existsByIdEvlSnAndIdUserSn(evlSn, userSn);
    }
}