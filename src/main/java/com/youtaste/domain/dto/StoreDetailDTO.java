package com.youtaste.domain.dto;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import com.youtaste.domain.entity.StoreEntity;

import lombok.AllArgsConstructor;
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
    private List<String> amenity; // 편의사항 amtySrvc
    private Map<String, Integer> menuObj;//메뉴
    
    public static StoreDetailDTO fromEntity(StoreEntity entity) {
        //위도/경도 체크
        if (entity.getLat() == null || entity.getLot() == null) {
            return null;
        }

        String fullAddress = entity.getRoadNmAddr() + " " + entity.getDaddr();
        String openTm = formatTime(entity.getBgngTm());
        String closeTm = formatTime(entity.getDdlnTm());
        
        // 1. 지저분한 amenity 문자열 정리
        String rawAmenity = entity.getAmtySrvc(); // "["pet", "takeout"]"
        List<String> amenityList = new ArrayList<>();

        if (rawAmenity != null) {
            // 특수문자 [ ] " 를 모두 제거
            String cleanAmenity = rawAmenity.replace("[", "")
						                    .replace("]", "")
						                    .replace("\"", "")
						                    .replace(" ", ""); 
                                  
               	amenityList = Arrays.asList(cleanAmenity.split(","));
        }

        return StoreDetailDTO.builder()
                // --- 부모 필드 ---
                .bplcSn(entity.getBplcSn()) 
                .address(fullAddress)
                .bplcNm(entity.getBplcNm()) 
                .bgngTm(openTm)
                .ddlnTm(closeTm)
                .bplcPhoto(entity.getBplcPhoto())
                .lat(entity.getLat())
                .lot(entity.getLot())
                .stdgCd(entity.getStdgCd())
                .avg(entity.getAvg())
                .stdgCtpvCd(entity.getStdgCtpvCd())
                .sggCd(entity.getSggCd())
                .storeCatName(entity.getStoreCat() != null ? entity.getStoreCat().getStoreCatName() : "")
                
                // --- 자식 필드 ---
                .tel(entity.getBplcTelno())
                .amenity(amenityList)
                .menuObj(entity.getMenuMap())
                .build(); 
    }
    
	// 시간 포맷팅
	private static String formatTime(String time) {
	    if (time == null || time.length() < 4) return time;
	    return time.substring(0, 2) + ":" + time.substring(2, 4);
	}
}
