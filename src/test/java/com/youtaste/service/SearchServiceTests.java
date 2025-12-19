package com.youtaste.service;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.youtaste.domain.dto.RegionListDTO;
import com.youtaste.domain.entity.ReportEntity;
import com.youtaste.repository.RegionListRepository;

import lombok.extern.log4j.Log4j2;

@SpringBootTest
//@AutoConfigureMockMvc  
@Log4j2
public class SearchServiceTests {
	
	@Autowired
	SearchService searchService;
	
	@Test @Disabled
	void testSelectAllSido() {
		List<RegionListDTO.SidoSummary> sidoList = searchService.selectSidoList();
		
		log.info(">>> 시도 리스트 = {}", sidoList);
	}
	
	@Test @Disabled
	void testSelectAllSgg() {
		String sidoCd = "48"; 
		List<RegionListDTO.SggSummary> sggList = searchService.selectSggList(sidoCd);
		if(sggList.isEmpty()) {
			log.info("조회된 시군구가 없습니다. ( 시도 코드 :" + sidoCd + " )" );
		} else {
			log.info(sidoCd + "지역 시군구 리스트 개수 --> " + sggList.size());
			sggList.forEach(sgg -> {				
				log.info("시군구명: " + sgg.getSggNm() + ", 시군구코드 : " + sgg.getSggCd());
			});
		}
		
		log.info(">>> 시군구 리스트 = {}", sggList);
	}
	
	@Test @Disabled
	void testSelectAllDong() {
		String sggCd = "48127";
		List<RegionListDTO.DongSummary> dongList = searchService.selectDongList(sggCd);
		
		log.info(">>> 동 리스트 = {}", dongList);
	}
}
