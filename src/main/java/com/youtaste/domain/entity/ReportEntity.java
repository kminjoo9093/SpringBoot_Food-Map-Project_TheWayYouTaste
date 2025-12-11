package com.youtaste.domain.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "report")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@SequenceGenerator(
        name = "report_seq_generator",       // JPA에서 사용할 이름
        sequenceName = "REPORT_SEQ",         // 오라클에 존재하는 시퀀스
        allocationSize = 1
)
public class ReportEntity {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "report_seq_generator"
    )
    @Column(name = "DCLR_SN", nullable = false)
    private int dclrSn; // 신고 일련번호

    @Column(name = "USER_SN", nullable = false)
    private int userSn; // 사용자 일련번호

    @Column(name = "BPLC_SN", nullable = false)
    private int bplcSn; // 사업장 일련번호

    @Column(name = "DCLR_TTL", nullable = false, length = 100)
    private String dclrTtl; // 신고 제목

    
    @Column(name = "DCLR_CN", nullable = false, length = 4000)
    private String dclrCn; // 신고 내용

    @Column(name = "DCLR_CAT_NO", nullable = false)
    private int dclrCatNo; // 신고 카테고리 번호
    
    @Column(name = "PRCS_YN", columnDefinition = "CHAR(1)")
    private String prcsYn; //처리 여부
}
