package com.youtaste.repository;

import java.util.List;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.youtaste.domain.dto.RegionListDTO;
import com.youtaste.domain.entity.StoreCategoryEntity;

import lombok.extern.log4j.Log4j2;

@SpringBootTest
//@AutoConfigureMockMvc  
@Log4j2
public class SearchRepositoryTests  {

	@Autowired
	StoreCategoryRepository storeCategoryRepository;
	
	@Autowired
	RegionListRepository regionListRepository;
	
	//음식 카테고리 리스트
	@Test @Disabled
	void testSelectAllCategory() {
		List<StoreCategoryEntity> categories = storeCategoryRepository.findAll();
		log.info("카테고리 리스트 --> " + categories);
	}
	
	//지역 필터 리스트
	@Test @Disabled
	void testSelectAllSidoList() {
		List<RegionListDTO.SidoSummary> sidoList = regionListRepository.selectSidoList();
		log.info("시도 리스트 --> " + sidoList);
	}
	
	@Test //@Disabled
	void testSelectAllSggList() {
		List<RegionListDTO.SggSummary> sggList = regionListRepository.selectSggList();
		log.info("시군구 리스트 --> " + sggList);
	}
	
	@Test @Disabled
	void testSelectAllDongList() {
		List<RegionListDTO.DongSummary> dongList = regionListRepository.selectDongList();
		log.info("동 리스트 --> " + dongList);
	}
	
}
