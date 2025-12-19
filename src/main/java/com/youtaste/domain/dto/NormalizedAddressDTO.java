package com.youtaste.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter  // 추가
@AllArgsConstructor
@NoArgsConstructor // 추가
public class NormalizedAddressDTO {
    private String city;        // ctpvNm (경남)
    private String district;    // sggNm (진주시)
    private String dong;        // sttyEmdNm (대안동)
    private String sidoCode;    // stdgCtpvCd (48) - 최대 2자
    private String sggCd;       // sggCd (48170) - 최대 5자
    private String bcode;       // stdgCd (4817010900)
}