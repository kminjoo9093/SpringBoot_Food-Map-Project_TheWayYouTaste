package com.youtaste.presentation;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.youtaste.domain.dto.ReviewDTO;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest
@AutoConfigureMockMvc
class ReviewControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test @Disabled
    void reviewRegisterJsonOnlyTest() throws Exception {
        // DTO 준비
        ReviewDTO dto = ReviewDTO.builder()
                .bplcSn(1)
                .userSn(100)
                .evlScr(5)
                .evlCn("TDD 리뷰 등록 테스트 - JSON만")
                .evlYmd("2025-01-01")
                .likeSum(0)
                .build();

        // JSON만 POST (이미지 없음)
        mockMvc.perform(multipart("/api/review")
                .param("review", objectMapper.writeValueAsString(dto))
                .contentType(MediaType.MULTIPART_FORM_DATA))
                .andExpect(status().isOk());
                // .andExpect(content().string("1")); // 리뷰 번호는 DB 상태에 따라 다를 수 있음
    }
    
    @Test
    public void testGetReviews() throws Exception {
        mockMvc.perform(get("/api/reviews/1000"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$").isArray())
               .andDo(print());
    }
}
