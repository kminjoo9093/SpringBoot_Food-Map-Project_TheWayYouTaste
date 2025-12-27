package com.youtaste.service;

import com.youtaste.domain.entity.ReviewLikeEntity;
import com.youtaste.domain.entity.ReviewLikeId;
import com.youtaste.repository.ReviewLikeRepository;
import com.youtaste.service.impl.ReviewLikeServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import static org.mockito.Mockito.*;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@SpringBootTest
public class ReviewLikeServiceTest {

    private static final Logger logger = LogManager.getLogger(ReviewLikeServiceTest.class); 

    @InjectMocks
    private ReviewLikeServiceImpl reviewLikeService; 

    @Mock
    private ReviewLikeRepository reviewLikeRepository; 

    private int evlSn = 1; 
    private int userSn = 100; 
    private ReviewLikeId id;

    @BeforeEach
    void setUp() {
        id = new ReviewLikeId(evlSn, userSn); 
    }

    @Test @Disabled
    void testToggleLike_AddLike() {
        when(reviewLikeRepository.existsById(id)).thenReturn(false); 

        reviewLikeService.toggleLike(evlSn, userSn);

        // then: 좋아요가 추가되었는지 확인
        verify(reviewLikeRepository, times(1)).save(any(ReviewLikeEntity.class)); // 좋아요 추가가 한 번 호출되었는지 확인
        logger.info("testToggleLike_AddLike 테스트 완료"); // 테스트 완료 로그 추가
    }

    @Test @Disabled
    void testToggleLike_RemoveLike() {
        // given: 좋아요가 이미 눌린 상태
        when(reviewLikeRepository.existsById(id)).thenReturn(true); // 좋아요가 눌린 상태라고 가정

        // when: 좋아요를 취소한다.
        reviewLikeService.toggleLike(evlSn, userSn);

        // then: 좋아요 취소가 한 번 호출되었는지 확인
        verify(reviewLikeRepository, times(1)).deleteById(id); // 좋아요 삭제가 한 번 호출되었는지 확인
        logger.info("testToggleLike_RemoveLike 테스트 완료"); // 테스트 완료 로그 추가
    }
}
