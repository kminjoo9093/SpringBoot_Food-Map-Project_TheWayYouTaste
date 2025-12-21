package com.youtaste.domain.dto;

import java.math.BigDecimal;
import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class StoreDetailDTO extends SearchStoreDTO {

    private String tel; // 전화번호 bplcTelno
    private String amenity; // 편의사항 amtySrvc
    private Map<String, String> menuObj;//메뉴
}
