package com.youtaste.domain.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


@Entity
@Table(name = "Review")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString

public class ReviewEntity {
	
	@Id
	
	@SequenceGenerator(
	        name = "register_seq_review",       // JPA에서 사용할 이름
	        sequenceName = "Review_SEQ",         // 오라클에 존재하는 시퀀스
	        allocationSize = 1
	)
	
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "register_seq_review"
    )
	
	@Column(name = "EVL_SN", nullable = false)
	private int evlSn; // 평가 일련번호
	
	@Column(name = "BPLC_SN" , nullable = false)
	private int bplcSn; // 사업장 일련번호
	
	@Column(name = "USER_SN", nullable = false)
	private int userSn; // 사용자 일련번호
	
	@Column(name = "EVL_SCR", columnDefinition = "BINARY_DOUBLE")
	private double evlScr; // 평가 점수
	
	@Column(name = "EVL_CN", length = 500)
	private String evlCn; // 평가 내용

	@Column(name = "EVL_PHOTO_1")
	private String evlPhoto1; // 평가 이미지 1
	
	@Column(name = "EVL_PHOTO_2")
	private String evlPhoto2; // 평가 이미지 2
	
	@Column(name = "EVL_PHOTO_3")
	private String evlPhoto3; // 평가 이미지 3
	
	@Column(name ="EVL_YMD", columnDefinition = "CHAR(10)", nullable = false)
	private String evlYmd; // 평가일
	
//	@Column(name ="LIKE_SUM", columnDefinition = "NUMBER(5)")
//	private int likeSum; // 평가 좋아요
	
}
