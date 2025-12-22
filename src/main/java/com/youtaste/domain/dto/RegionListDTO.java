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
//        String getSggCd();
    }
}
