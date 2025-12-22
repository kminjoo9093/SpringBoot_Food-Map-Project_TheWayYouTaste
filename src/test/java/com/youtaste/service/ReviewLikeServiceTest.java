package com.youtaste.service;

import com.youtaste.domain.entity.ReviewLikeEntity;
import com.youtaste.domain.entity.ReviewLikeId;
import com.youtaste.repository.ReviewLikeRepository;
import com.youtaste.service.impl.ReviewLikeServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import static org.mockito.Mockito.*;

import org.junit.jupiter.api.extension.ExtendWith;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@SpringBootTest
public class ReviewLikeServiceTest {

    private static final Logger logger = LogManager.getLogger(ReviewLikeServiceTest.class); // 로거 인스턴스

    @InjectMocks
    private ReviewLikeServiceImpl reviewLikeService; // 구현체 사용

    @Mock
    private ReviewLikeRepository reviewLikeRepository; // Mock repository

    private int evlSn = 1; // 리뷰 일련번호
    private int userSn = 100; // 사용자 일련번호
    private ReviewLikeId id;

    @BeforeEach
    void setUp() {
        id = new ReviewLikeId(evlSn, userSn); // 복합 PK 초기화
    }

    @Test
    void testToggleLike_AddLike() {
        // given: 좋아요가 아직 눌리지 않은 상태
        when(reviewLikeRepository.existsById(id)).thenReturn(false); // 좋아요가 눌리지 않았다고 가정

        // when: 좋아요를 누른다.
        reviewLikeService.toggleLike(evlSn, userSn);

        // then: 좋아요가 추가되었는지 확인
        verify(reviewLikeRepository, times(1)).save(any(ReviewLikeEntity.class)); // 좋아요 추가가 한 번 호출되었는지 확인
        logger.info("testToggleLike_AddLike 테스트 완료"); // 테스트 완료 로그 추가
    }

    @Test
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
