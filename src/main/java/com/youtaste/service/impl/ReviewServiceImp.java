package com.youtaste.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.youtaste.domain.dto.ReviewDTO;
import com.youtaste.domain.entity.ReviewEntity;
import com.youtaste.repository.MembershipRepository;
import com.youtaste.repository.ReviewRepository;
import com.youtaste.repository.StoreRepository;
import com.youtaste.service.ReviewService;

import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ReviewServiceImp implements ReviewService {
    
    private final ReviewRepository reviewRepository;
    private final StoreRepository storeRepository;
    private final MembershipRepository membershipRepository;

    @Override
    public int register(ReviewDTO dto) {
        // 1. 리뷰 저장
        ReviewEntity entity = dtoToEntity(dto);
        ReviewEntity saved = reviewRepository.save(entity);

        // 2. 평균 점수 가져오기 (null 체크 필수)
        Double avgFromDb = reviewRepository.getAverageRatingByBplcSn(dto.getBplcSn());
        
        if (avgFromDb != null) {
            // 3. 매장 조회 및 업데이트
            storeRepository.findById(dto.getBplcSn()).ifPresent(store -> {
                try {
                    BigDecimal finalAvg = BigDecimal.valueOf(avgFromDb)
                            .setScale(1, RoundingMode.HALF_UP);
                    store.setAvg(finalAvg);
                } catch (Exception e) {
                    // 로그를 찍어 점수 변환 에러인지 확인
                    System.out.println("평균점수 변환 에러: " + e.getMessage());
                }
            });
        }
        return saved.getEvlSn();
    }

    @Override
    @Transactional(readOnly = true)
    public ReviewDTO read(int evlSn) {
        ReviewEntity entity = reviewRepository.findById(evlSn)
                .orElseThrow(() -> new IllegalArgumentException("리뷰 없음: " + evlSn));
        return entityToDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReviewDTO> getReviewsByStoreId(int bplcSn) {
        List<ReviewEntity> reviews = reviewRepository.findByBplcSnOrderByEvlSnDesc(bplcSn);
        
        return reviews.stream()
                .map(entity -> {
                    ReviewDTO dto = entityToDto(entity);
                    
                    // MembershipRepository를 통해 닉네임 조회
                    Optional<String> nicknameOpt = membershipRepository.findNicknameByUserSn(entity.getUserSn());
                    dto.setNickname(nicknameOpt.orElse("알 수 없음"));
                    
                    return dto;
                })
                .collect(Collectors.toList());
    }

	@Override
	public int updateLikeCount(int evlSn, boolean isPlus) {
		// TODO Auto-generated method stub
		return 0;
	}
    
//    @Override
//    @Transactional
//    public int updateLikeCount(int evlSn, boolean isPlus) {
//        ReviewEntity review = reviewRepository.findById(evlSn)
//                .orElseThrow(() -> new RuntimeException("리뷰를 찾을 수 없습니다."));
//
//        if (isPlus) {
//            review.setLikeSum(review.getLikeSum() + 1);
//        } else {
//            if (review.getLikeSum() > 0) {
//                review.setLikeSum(review.getLikeSum() - 1);
//            }
//        }
//
//        return review.getLikeSum();
//    }
}