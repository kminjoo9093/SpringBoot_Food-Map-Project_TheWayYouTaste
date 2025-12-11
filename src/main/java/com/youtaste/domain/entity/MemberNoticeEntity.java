package com.youtaste.domain.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "USERNOTICE")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class MemberNoticeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "user_notice_seq_generator")
    @SequenceGenerator(
            name = "user_notice_seq_generator",
            sequenceName = "USERNOTICE_SEQ",
            allocationSize = 1
    )
    @Column(name = "NOTI_SN", nullable = false)
    private int notiSn; // 공지사항 일련번호

    @Column(name = "USER_SN", nullable = false)
    private int userSn; // 사용자 일련번호

    @Column(name = "PRCS_YN", columnDefinition = "CHAR(1)")
    private String prcsYn; //처리 여부

    @Column(name = "NOTI_TTL", nullable = false, length = 100)
    private String notiTtl; // 공지사항 제목

    @Column(name = "NOTI_CN", nullable = false, length = 1000)
    private String notiCn; // 공지사항 내용
}
