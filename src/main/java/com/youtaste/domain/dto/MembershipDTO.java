package com.youtaste.domain.dto;

import lombok.Data;

@Data
public class MembershipDTO {
    private Long userSn;          // 유저 고유 번호
    private String nickname;      // 닉네임
    private String userMblTelno;  // 핸드폰 번호
    private String userEmlAddr;   // 전자 메일
    // 필요한 경우 비밀번호 등 추가
}
