package com.youtaste.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ReviewDTO {

	private int evlSn;      // 시퀀스 번호
    private int bplcSn;  // 업소 번호
    private int userSn;  // 사용자 번호
    private double evlScr;  // 점수
    private String evlPhoto1; // 이미지
    private String evlPhoto2;
    private String evlPhoto3;
    private String evlCn;    // 내용
    private String evlYmd;   // 날짜
    private int likeSum;  // 좋아요 합계
    private String nickname; // 닉네임
	
}
