package com.youtaste.service;

import com.youtaste.domain.dto.ReviewDTO;
import com.youtaste.domain.entity.ReviewEntity;

import java.util.List;

public interface ReviewService {
    
    int register(ReviewDTO dto);
    
    ReviewDTO read(int evlSn);
    
    // 가게 리뷰 리스트 조회
    List<ReviewDTO> getReviewsByStoreId(int bplcSn);

    // Entity → DTO
    default ReviewDTO entityToDto(ReviewEntity entity) {
        return ReviewDTO.builder()
                .evlSn(entity.getEvlSn())
                .bplcSn(entity.getBplcSn())
                .userSn(entity.getUserSn())
                .evlScr(entity.getEvlScr())
                .evlCn(entity.getEvlCn())
                .evlPhoto1(entity.getEvlPhoto1())
                .evlPhoto2(entity.getEvlPhoto2())
                .evlPhoto3(entity.getEvlPhoto3())
                .evlYmd(entity.getEvlYmd())
//                .likeSum(entity.getLikeSum())
                .nickname("알 수 없음") // 기본값
                .build();
    }
    
    // DTO → Entity
    default ReviewEntity dtoToEntity(ReviewDTO dto) {
        return ReviewEntity.builder()
                .evlSn(dto.getEvlSn())
                .bplcSn(dto.getBplcSn())
                .userSn(dto.getUserSn())
                .evlScr(dto.getEvlScr())
                .evlCn(dto.getEvlCn())
                .evlPhoto1(dto.getEvlPhoto1())
                .evlPhoto2(dto.getEvlPhoto2())
                .evlPhoto3(dto.getEvlPhoto3())
                .evlYmd(dto.getEvlYmd())
//                .likeSum(dto.getLikeSum())
                .build();
    }
    
    int updateLikeCount(int evlSn, boolean isPlus);

}
