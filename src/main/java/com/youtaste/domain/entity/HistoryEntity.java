package com.youtaste.domain.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "History")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@SequenceGenerator(
        name = "history_seq_generator",
        sequenceName = "History_SEQ", // 오라클 시퀀스명
        allocationSize = 1
)
public class HistoryEntity {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "history_seq_generator"
    )
    @Column(name = "BPLC_SN", nullable = false)
    private int bplcSn; // 사업장 일련번호

    @Column(name = "USER_SN", nullable = false)
    private int userSn; // 사용자 일련번호

    @Column(name = "BRNO", nullable = false, columnDefinition = "CHAR(10)")
    private String brno; // 사업자 등록번호

    @Column(name = "RPRSV_NM", length = 100)
    private String rprsvNm; // 가게 이미지 경로
    
    @Column(name = "ROAD_NM_ADDR", nullable = false, length = 200)
    private String roadNmAddr; // 도로명 주소

    @Column(name = "DADDR", nullable = false, length = 200)
    private String daddr; // 상세주소

    @Column(name = "BPLC_NM", nullable = false, length = 200)
    private String bplcNm; // 사업장명

    @Column(name = "BGNG_TM", columnDefinition = "CHAR(4)")
    private String bgngTm; // 영업 시작 시간 (HHmm)

    @Column(name = "DDLN_TM", columnDefinition = "CHAR(4)")
    private String ddlnTm; // 영업 종료 시간 (HHmm)

    @Column(name = "STORE_CAT_NO", nullable = false)
    private int storeCatNo; // 가게 카테고리 번호

    @Column(name = "USER_REG")
    private Integer userReg; // 사용자 등록 여부 (0/1)

    @Column(name = "BPLC_TELNO", length = 13)
    private String bplcTelno; // 전화번호

    @Column(name = "CERT_PHOTO", length = 300)
    private String certPhoto; // 가게 이미지 경로
    
    @Column(name = "BPLC_PHOTO", length = 150)
    private String bplcPhoto; // 가게 이미지 경로

    @Column(name = "BZMN_REG")
    private Integer bzmnReg; // 사업자 등록 여부 (0/1)

    @Column(name = "PRCS_REG_YMD")
    private LocalDate prcsRegYmd; // 처리/등록 일자

    @Column(name = "STDG_CD", nullable = false, columnDefinition = "CHAR(10)")
    private String stdgCd; // 법정동 코드
    
    @Column(name = "STDG_CTPV_CD", nullable = false, columnDefinition = "CHAR(2)")
    private String stdgCtpvCd; // 법정동 시코드
    
    @Column(name = "STTY_EMD_NM", nullable = false, length = 40)
    private String sttyEmdNm; // 읍면동 명
    
    @Column(name = "CTPV_NM", nullable = false, length = 40)
    private String ctpvNm; // 시도 명
    
    @Column(name = "SGG_NM", nullable = false, length = 40)
    private String sggNm; // 시군구 명
    
    @Column(name = "SGG_CD", nullable = false, columnDefinition = "CHAR(5)")
    private String sggCd; // 시군구 코드
    
    @Column(name = "AMTY_SRVC", length = 50)
    private String amtySrvc; // 편의사항
    
    @Column(name = "MENU_NM_1", nullable = false, length = 1000)
    private String menuNm1; // 메뉴 명
    
    @Column(name = "MENU_PRC_1", nullable = false, length = 1000)
    private String menuPrc1; // 메뉴 가격


}
