package com.youtaste.presentation;

import com.youtaste.controller.ReviewLikeController;
import com.youtaste.service.ReviewLikeService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean; // 패키지 변경됨
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ReviewLikeController.class)
public class ReviewLikeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ReviewLikeService reviewLikeService;

    @Test
    @DisplayName("리뷰 좋아요 요청 성공 테스트")
    void reviewLikeTest() throws Exception {
        // 테스트할 API 경로를 적절히 수정하세요 (예: /api/reviews/1/like)
        Long reviewId = 1L;

        mockMvc.perform(post("/api/review/" + reviewId + "/like")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }
}