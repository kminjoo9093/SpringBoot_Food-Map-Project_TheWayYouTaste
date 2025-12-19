package com.youtaste.domain.dto;


import lombok.Builder;
import lombok.Data;

//@Data
//@Builder
public class RegionListDTO {
	
	// 1. 시도 목록용 인터페이스
    public interface SidoSummary {
        String getSidoCd();
        String getSidoNm();
    }

    // 2. 시군구 목록용 인터페이스
    public interface SggSummary {
        String getSggCd();
        String getSggNm();
        String getSidoCd();
    }
    
    // 3. 동 목록용 인터페이스
    public interface DongSummary {
        String getDgCd();
        String getDgNm();
        String getSggCd();
    }
	
//    private String dgCd;   // 지역 코드 (PK)
//    private String sidoNm;   // 시도명
//    private String sggNm;    // 시군구명
//    private String dgNm; // 법정 읍면동명
//    private String sggCd;    // 시군구 코드
//    private String sidoCd; // 시도 코드
//    
//    public static RegionListDTO fromEntity(RegionEntity entity) {
//        return RegionListDTO.builder()
//                .dgCd(entity.getStdgCd()) //법정동 코드 (PK)
//                .sidoNm(entity.getCtpvNm()) //시도명
//                .sggNm(entity.getSggNm()) //시군구명
//                .dgNm(entity.getStdgEmdNm()) //법정 읍면동명
//                .sggCd(entity.getSggCd()) //시군구 코드
//                .sidoCd(entity.getStdgCtpvCd()) //시도 코드
//
//                .build();
//    }
//    
//    public RegionListDTO() {}
    
//    // 시도 코드로 중복 제거 (시도명, 시도코드만 사용)
//    public static RegionListDTO ofSido(String sidoCd, String sidoNm) {
//    	.sidoCd(getStdgCtpvCd()) //시도 코드
//        .sidoNm(getCtpvNm()) //시도명
//    }
//
//    // 시군구 코드로 중복 제거 (시군구코드, 시군구명, 시도코드 사용)
//    public static RegionListDTO ofSigungu (String sggCd, String sggNm, String sidoCd) {
//    	.sggCd(getSggCd()) //시군구 코드
//        this.sggNm = sggNm;
//        this.sidoCd = sidoCd;
//    }
//
//    // 동 코드로 중복 제거 (동코드, 동명, 시도코드 사용)
//    public static RegionListDTO ofDong (String dgCd, String dgNm, String sidoCd) {
//        this.dgCd = dgCd;
//        this.dgNm = dgNm;
//        this.sidoCd = sidoCd;
//    }
}
