package com.youtaste.domain.dto;

import java.math.BigDecimal;

import com.youtaste.domain.entity.StoreCategoryEntity;
import com.youtaste.domain.entity.StoreEntity;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
public class SearchStoreDTO {
    private int bplcSn; // 사업장 일련번호
    private String address; //도로명 + 상세주소
    private String bplcNm; // 매장명
    private String bgngTm; // 영업 시작 시간 (HHmmss)
    private String ddlnTm; // 영업 종료 시간 (HHmmss)
    private String bplcPhoto; // 가게 사진
    private BigDecimal lat; //위도
    private BigDecimal lot; //경도
    private String stdgCd; // 법정동 코드
    private BigDecimal avg; // 평점
    private String stdgCtpvCd; // 시도 코드
    private String sggCd; // 시군구코드
    private String storeCatName; //매장 카테고리
    private Long reviewCount; // 가져올 리뷰
    
    public static SearchStoreDTO fromEntity(StoreEntity entity) {
    	
        String fullAddress = entity.getRoadNmAddr() + entity.getDaddr();//도로명 + 상세주소
        String openTm = formatTime(entity.getBgngTm());
        String closeTm = formatTime(entity.getDdlnTm());
	    
        if (entity.getLat() == null || entity.getLot() == null) {
            return null;
        }
        
        return SearchStoreDTO.builder()
                .bplcSn(entity.getBplcSn()) 
                .address(fullAddress) //도로명 + 상세주소
                .bplcNm(entity.getBplcNm()) 
                .bgngTm(openTm) // 영업 시작 시간 (HHmmss)
                .ddlnTm(closeTm) // 영업 종료 시간 (HHmmss)
                .bplcPhoto(entity.getBplcPhoto()) // 가게 사진
                .lat(entity.getLat()) //위도
                .lot(entity.getLot()) //경도
                .stdgCd(entity.getStdgCd()) // 법정동 코드
                .avg(entity.getAvg()) // 평점
                .stdgCtpvCd(entity.getStdgCtpvCd()) // 시도 코드
                .sggCd(entity.getSggCd()) // 시군구코드
                // 카테고리 엔티티와 연결되어 있다면 이름을 가져옴
                .storeCatName(entity.getStoreCat() != null ? entity.getStoreCat().getStoreCatName() : "")
                
                .build();
    }
    
	// 시간 포맷팅
	private static String formatTime(String time) {
	    if (time == null || time.length() < 4) return time;
	    return time.substring(0, 2) + ":" + time.substring(2, 4);
	}
}

