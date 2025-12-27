package com.youtaste.domain.dto;

import lombok.Data;

@Data
public class MembershipDTO {
    private Long userSn;          // 유저 고유 번호
    private String nickname;      // 닉네임
    private String userMblTelno;  // 핸드폰 번호
    private String userEmlAddr;   // 전자 메일
}
