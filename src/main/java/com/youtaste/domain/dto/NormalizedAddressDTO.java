package com.youtaste.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class NormalizedAddressDTO {
	private String city;        // 창원시
    private String district;    // 마산합포구
    private String dong;        // 해운동

    private String sidoCode;    // 48
    private String bcode;       // 4812515800
}
