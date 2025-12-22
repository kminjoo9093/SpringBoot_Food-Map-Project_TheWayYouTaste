package com.youtaste.method;

import com.youtaste.domain.dto.NormalizedAddressDTO;

public class AddressNormalizer {

    public static NormalizedAddressDTO normalize(String sido, String sigungu, String bname, String bcode) {
        NormalizedAddressDTO dto = new NormalizedAddressDTO();

        // 1. 시도 명칭 (경남)
        dto.setCity((sido != null && sido.length() > 2) ? sido.substring(0, 2) : sido);
        
        // 2. 시군구 명칭 (진주시)
        dto.setDistrict(sigungu);
        
        // 3. 동 명칭 (대안동)
        dto.setDong(bname);
        
        // 4. 시도 코드 (반드시 2자리만 추출: 48)
        if (bcode != null && bcode.length() >= 2) {
            dto.setSidoCode(bcode.substring(0, 2)); 
        } else {
            dto.setSidoCode("48");
        }
        
        // 5. 시군구 코드 (반드시 5자리만 추출: 48170)
        if (bcode != null && bcode.length() >= 5) {
            dto.setSggCd(bcode.substring(0, 5));
        }
        
        // 6. 전체 코드 (10자리)
        dto.setBcode(bcode);

        return dto;
    }
}