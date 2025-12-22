package com.youtaste.repository;

import com.youtaste.domain.entity.ReviewLikeEntity;
import com.youtaste.domain.entity.ReviewLikeId;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional // 테스트 후 롤백
public class ReviewLikeRepositoryTest {

    @Autowired
    private ReviewLikeRepository reviewLikeRepository;

    @Test @Disabled
    void testLikeRepositoryCRUD() {
        // Given: 테스트용 데이터 준비
        int evlSn = 1; // 리뷰 일련번호
        int userSn = 100; // 사용자 일련번호
        ReviewLikeId id = new ReviewLikeId(evlSn, userSn);
        
        // 좋아요 정보 생성
        ReviewLikeEntity like = ReviewLikeEntity.builder()
                .id(id)
                .build();

        // When: 좋아요 추가
        reviewLikeRepository.save(like);

        // Then: 해당 좋아요가 DB에 저장되었는지 확인
        boolean exists = reviewLikeRepository.existsById(id);
        assertThat(exists).isTrue();  // 좋아요가 저장되었는지 확인

        // 리뷰의 좋아요 수를 확인
        long count = reviewLikeRepository.countByIdEvlSn(evlSn);
        assertThat(count).isEqualTo(1);  // 해당 리뷰의 좋아요 수가 1이어야 함

        // When: 좋아요 삭제
        reviewLikeRepository.deleteById(id);

        // Then: 삭제 후 좋아요가 존재하지 않는지 확인
        boolean existsAfterDelete = reviewLikeRepository.existsById(id);
        assertThat(existsAfterDelete).isFalse();  // 좋아요가 삭제되었으므로 false여야 함

        long countAfterDelete = reviewLikeRepository.countByIdEvlSn(evlSn);
        assertThat(countAfterDelete).isEqualTo(0);  // 삭제 후 좋아요 수가 0이어야 함
    }
}
