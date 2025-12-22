package com.youtaste.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.Console;
import java.util.List;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.youtaste.domain.dto.ReviewDTO;

@SpringBootTest
@Transactional
class ReviewServiceTest {

    @Autowired
    private ReviewService reviewService;

    @Test @Disabled
    void 리뷰_등록_조회() {
        ReviewDTO dto = ReviewDTO.builder()
                .bplcSn(1)
                .userSn(100)
                .evlScr(5)
                .evlCn("가성비 최고")
                .evlYmd("2025-01-01")
                .likeSum(0)
                .build();

        int evlSn = reviewService.register(dto);
        assertTrue(evlSn > 0);

        ReviewDTO result = reviewService.read(evlSn);
        assertEquals("가성비 최고", result.getEvlCn());
    }
    
    @Test
    void testGetReviewsByStoreId() {
        int bplcSn = 1; // 테스트할 가게 ID

        List<ReviewDTO> reviews = reviewService.getReviewsByStoreId(bplcSn);

        // 조회 결과가 존재하는지 확인
        assertThat(reviews).isNotNull();
        assertThat(reviews.size()).isGreaterThan(0);

        // DTO 변환이 잘 되었는지 확인
        reviews.forEach(r -> {
            assertThat(r.getBplcSn()).isEqualTo(bplcSn);
            System.out.println(r);
        });
    }

}
