package com.youtaste.service;

import java.util.List;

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
	RegionListRepository regionListRepository;
	
	@Test @Disabled
	void testSelectAllSido() {
		List<RegionListDTO.SidoSummary> sidoList = regionListRepository.selectSidoList();
		
		log.info(">>> 시도 리스트 = {}", sidoList);
	}
	
	@Test @Disabled
	void testSelectAllSgg() {
		List<RegionListDTO.SggSummary> sggList = regionListRepository.selectSggList();
		
		log.info(">>> 시군구 리스트 = {}", sggList);
	}
	
	@Test @Disabled
	void testSelectAllDong() {
		List<RegionListDTO.DongSummary> dongList = regionListRepository.selectDongList();
		
		log.info(">>> 동 리스트 = {}", dongList);
	}
}
