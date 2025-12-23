package com.youtaste.domain.entity;

import java.util.Date;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "MEMBERSHIP")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@SequenceGenerator(
        name = "user_seq_generator",
        sequenceName = "Membership_SEQ", 
        allocationSize = 1
)
public class MembershipEntity {
    
    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "user_seq_generator"
    )
    @Column(name = "USER_SN", nullable = false, precision = 5)
    private int userSn;

    @Column(name = "NICKNAME", nullable = false, length = 50)
    private String nickname;

    @Column(name = "USER_EML_ADDR", nullable = false, length = 150)
    private String userEmlAddr;

    @Column(name = "USER_PSWD", nullable = false, length = 150)
    private String userPswd;

    @Column(name = "USER_NM", nullable = false, length = 10)
    private String userNm;

    @Column(name = "USER_MBL_TELNO", nullable = false, length = 11)
    private String userMblTelno;

    @Column(name = "FRST_REG_DT", nullable = false, columnDefinition = "CHAR(14)")
    private String frstRegDt;

    @Column(name = "LAST_MDFCN_DT")
    private Date lastMdfcnDt;

    @Column(name = "AUTHRT_YN", length = 1, columnDefinition = "CHAR(1)")
    private String authrtYn;
}