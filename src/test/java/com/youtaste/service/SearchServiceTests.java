package com.youtaste.service;

import java.util.List;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.youtaste.domain.dto.RegionListDTO;
import com.youtaste.domain.dto.SearchStoreDTO;
import com.youtaste.domain.dto.StoreDetailDTO;

import lombok.extern.log4j.Log4j2;

@SpringBootTest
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
	
	// 맛집 리스트(시군구&사용자 위치 기반)
	@Test @Disabled
	void testSelectStoreListBySgg() {
		String sggCd = "48127";
		List<SearchStoreDTO> storeList = searchService.selectStoreListBySgg(sggCd);
		
		log.info(">>> 시군구 기반 맛집 리스트 = {}", storeList);
	}
	
	//맛집 리스트(시도 기반)
	@Test @Disabled
	void testSelectStoreListBySido() {
		String sidoCd = "48";
		List<SearchStoreDTO> storeList = searchService.selectStoreListBySido(sidoCd);
		
		log.info("맛집 개수 {}", storeList.size());
		log.info(">>> 시도 기반 맛집 리스트 = {}", storeList);
	}
	
	//맛집 리스트(시도 기반)
	@Test @Disabled
	void testSelectStoreListByDong() {
		String dongCd = "4812710400";
		List<SearchStoreDTO> storeList = searchService.selectStoreListByDong(dongCd);
		
		log.info("맛집 개수 {}", storeList.size());
		log.info(">>> 읍면동 기반 맛집 리스트 = {}", storeList);
	}
	
	//맛집 리스트(전국)
	@Test @Disabled
	void testSelectAllStoreList() {
		List<SearchStoreDTO> storeList = searchService.selectAllStoreList();
		
		log.info("맛집 개수 {}", storeList.size());
		log.info(">>> 읍면동 기반 맛집 리스트 = {}", storeList);
	}
	
	//맛집 상세정보
	@Test @Disabled
	void findStoreInfo() {
		int storeId = 43;
		StoreDetailDTO storeInfo = searchService.findStoreInfo(storeId);
		
		log.info("매장 번호 --> {}" , storeInfo.getBplcSn());
		log.info("메뉴 --> {}", storeInfo.getMenuObj());
		
//		searchService.findStoreInfo(storeId)
//		 .ifPresent(store -> {
//		        log.info("매장명: " + store.getBplcNm());
//		        log.info("메뉴: " + store.getMenuMap());
//		 });
	}

}
