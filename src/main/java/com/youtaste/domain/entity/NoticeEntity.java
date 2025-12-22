package com.youtaste.domain.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "notice")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@SequenceGenerator(
        name = "notice_seq_generator",       // JPA에서 사용할 이름
        sequenceName = "Notice_SEQ",         // 오라클에 존재하는 시퀀스
        allocationSize = 1
)
public class NoticeEntity {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "notice_seq_generator"
    )
    @Column(name = "NOTI_SN", nullable = false)
    private Integer notiSn; // 신고 일련번호

    @Column(name = "USER_SN", nullable = false)
    private Integer userSn; // 사용자 일련번호

    @Column(name = "NOTI_TTL", nullable = false, length = 100)
    private String notiTtl; // 공지 제목

    @Column(name = "NOTI_CN", nullable = false, length = 4000)
    private String notiCn; // 공지 내용
    
    @Column(name = "PRCS_REG_YMD", nullable = false)
    private LocalDateTime prcsRegYmd; // 처리 일자

    @Column(name = "PRCS_YN", nullable = false, length = 1)
    private String prcsYn; // CHAR(1) → String

    @Column(name = "DCLR_CAT_NO", nullable = false)
    private Integer dclrCatNo; // 신고 카테고리 번호
    
    @Column(name = "LAT", precision = 6, scale = 4)
    private BigDecimal lat;

    @Column(name = "LOT", precision = 7, scale = 4)
    private BigDecimal lot;
}
