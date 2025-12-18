package com.youtaste.method;

import com.youtaste.domain.dto.NormalizedAddressDTO;

public class AddressNormalizer {

    public static NormalizedAddressDTO normalize(
            String sido,
            String sigungu,
            String bname,
            String bcode
    ) {

        String city;      // 창원시 / 진주시
        String district;  // 마산합포구 / 진주시

        // 1. sigungu 기준으로 시/구 분리
        if (sigungu.contains(" ")) {
            String[] parts = sigungu.split(" ");
            city = parts[0];          // 창원시
            district = parts[1];      // 마산합포구
        } else {
            city = sigungu;           // 진주시
            district = sigungu;
        }

        // 2. 법정동명 정리 (없으면 기본값)
        String dong = (bname == null || bname.isBlank())
                ? "기타"
                : bname;

        // 3. 시도 코드 (법정동 코드 앞 2자리)
        String sidoCode = null;
        if (bcode != null && bcode.length() >= 2) {
            sidoCode = bcode.substring(0, 2);
        }

        return new NormalizedAddressDTO(
                city,
                district,
                dong,
                sidoCode,
                bcode
        );
    }
}

