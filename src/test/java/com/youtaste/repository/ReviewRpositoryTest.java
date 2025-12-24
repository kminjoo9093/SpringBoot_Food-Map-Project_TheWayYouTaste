package com.youtaste.repository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.youtaste.domain.entity.ReviewEntity;

import lombok.extern.log4j.Log4j2;

@SpringBootTest
@Log4j2
class ReviewRpositoryTest {
	
	@Autowired
	private ReviewRepository reviewRepository;

	@Test @Disabled
	void testReview() {
		ReviewEntity reviewEntity = ReviewEntity.builder()
                .bplcSn(1)
                .userSn(100)
                .evlScr(5)
                .evlCn("Great service!")
                .evlYmd("2058-12-12")
                //.likeSum(10)
                .build();
        
        ReviewEntity savedReview = reviewRepository.save(reviewEntity);
        
        log.info("생성된 시퀀스 번호: " + savedReview.getEvlSn());
        assertNotNull(savedReview.getEvlSn());
    }
	
	 @Test @Disabled
	    void testFindByBplcSnOrderByEvlYmdDesc() {
	        int bplcSn = 1000; // 테스트할 가게 ID

	        List<ReviewEntity> reviews = reviewRepository.findByBplcSnOrderByEvlSnDesc(bplcSn);

	        // 조회된 리뷰가 존재하는지 확인
	        assertThat(reviews).isNotNull();

	        // 최신순으로 정렬되었는지 확인
	        for (int i = 1; i < reviews.size(); i++) {
	            String prevDate = reviews.get(i-1).getEvlYmd();
	            String currDate = reviews.get(i).getEvlYmd();
	            assertThat(prevDate.compareTo(currDate)).isGreaterThanOrEqualTo(0);
	        }

	        // 조회 결과 출력 (콘솔)
	        reviews.forEach(System.out::println);
	    }
	 

}
