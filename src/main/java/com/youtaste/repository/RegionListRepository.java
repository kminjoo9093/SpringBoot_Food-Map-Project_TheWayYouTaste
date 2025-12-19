package com.youtaste.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.youtaste.domain.dto.RegionListDTO;
import com.youtaste.domain.entity.RegionEntity;

public interface RegionListRepository extends JpaRepository<RegionEntity, String>{
	
	// DISTINCT로 두 컬럼을 선택하고 DTO로 매핑
	//시도 리스트
    @Query("SELECT DISTINCT r.stdgCtpvCd as sidoCd, r.ctpvNm as sidoNm FROM RegionEntity r ORDER BY r.ctpvNm ASC")
    List<RegionListDTO.SidoSummary> selectSidoList();
    
    //시군구 리스트
    @Query("SELECT DISTINCT r.sggCd as sggCd, r.sggNm as sggNm, r.stdgCtpvCd as sidoCd FROM RegionEntity r WHERE r.stdgCtpvCd=:sidoCd ORDER BY r.sggNm ASC")
    List<RegionListDTO.SggSummary> selectSggList(@Param("sidoCd") String sidoCd);
    
    //동 리스트
    @Query("SELECT DISTINCT r.stdgCd as dgCd, r.stdgEmdNm as dgNm, r.sggCd as sggCd FROM RegionEntity r WHERE r.sggCd=:sggCd ORDER BY r.stdgEmdNm ASC")
    List<RegionListDTO.DongSummary> selectDongList(@Param("sggCd") String sggCd);
    
}
