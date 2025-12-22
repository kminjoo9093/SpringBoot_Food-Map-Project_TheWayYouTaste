package com.youtaste.repository;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.youtaste.domain.dto.RegionListDTO;
import com.youtaste.domain.entity.StoreCategoryEntity;
import com.youtaste.domain.entity.StoreEntity;

import lombok.extern.log4j.Log4j2;

@SpringBootTest
@Log4j2
public class SearchRepositoryTests  {

	@Autowired
	StoreCategoryRepository storeCategoryRepository;
	
	@Autowired
	RegionListRepository regionListRepository;
	
	@Autowired
	SearchRepository searchRepository;
	
	@Autowired
	StoreDetailRepository storeDetailRepository;
	
	//음식 카테고리 리스트
	@Test @Disabled
	void testSelectAllCategory() {
		List<StoreCategoryEntity> categories = storeCategoryRepository.findAll();
		log.info("카테고리 리스트 --> " + categories);
	}
	
	//시도 리스트
	@Test @Disabled
	void testSelectAllSidoList() {
		List<RegionListDTO.SidoSummary> sidoList = regionListRepository.selectSidoList();
		log.info("시도 리스트 --> " + sidoList);
	}
	
	//시군구 리스트
	@Test @Disabled
	void testSelectSggList() {
		
	    String sidoCd = "48"; 

	    List<RegionListDTO.SggSummary> sggList = regionListRepository.selectSggList(sidoCd);
	    
	    if (sggList.isEmpty()) {
	        log.info("조회된 시군구가 없습니다. (시도코드: " + sidoCd + ")");
	    } else {
	        log.info(sidoCd + " 지역의 시군구 리스트 개수 --> " + sggList.size());
	        sggList.forEach(sgg -> {
	            log.info("시군구명: " + sgg.getSggNm() + ", 시군구코드: " + sgg.getSggCd());
	        });
	    }
	}
	
	//읍면동 리스트
	@Test @Disabled
	void testSelectDongList() {
		String sggCd = "48127";
		
		List<RegionListDTO.DongSummary> dongList = regionListRepository.selectDongList(sggCd);
		
		if(dongList.isEmpty()) {
			log.info("조회된 동이 없습니다. 시군구 코드 : " + sggCd );
		} else {			
			log.info("동 리스트 개수 --> " + dongList.size());
			dongList.forEach((dong) -> {				
				log.info(" 동 코드 : " + dong.getDgCd() + " 읍면동명 : " + dong.getDgNm());
			});
		}
	}
	
	//맛집 리스트(시군구 기반)
	@Test @Disabled
	void testSelectStoreListBySgg() {
		String sggCd = "48127";
		
		List<StoreEntity> storeList = searchRepository.selectStoreListBySgg(sggCd);
		log.info("시군구 기반 음식점 리스트 개수 --> " + storeList.size());
		storeList.forEach(store -> {	
			log.info(store);
			log.info("음식점 이름 --> " + store.getBplcNm() + "음식점 번호 --> " + store.getBplcSn());
		});
	}
	
	//맛집 리스트(시도 기반)
	@Test @Disabled
	void testSelectStoreListBySido() {
		String sidoCd = "48";
		
		List<StoreEntity> storeList = searchRepository.selectStoreListBySido(sidoCd);
		log.info("시도 기반 음식점 리스트 개수 --> " + storeList.size());
		storeList.forEach(store -> {	
			log.info(store);
			log.info("음식점 이름 --> " + store.getBplcNm() + "음식점 번호 --> " + store.getBplcSn());
		});
	}
	
	//맛집 리스트(동코드 기반)
	@Test @Disabled
	void testSelectStoreListByDong() {
		String dongCd = "4812710400";
		
		List<StoreEntity> storeList = searchRepository.selectStoreListByDong(dongCd);
		log.info("시도 기반 음식점 리스트 개수 --> " + storeList.size());
		storeList.forEach(store -> {	
			log.info(store);
			log.info("음식점 이름 --> " + store.getBplcNm() + "음식점 번호 --> " + store.getBplcSn());
		});
	}
	
	//맛집 리스트(전국)
	@Test @Disabled
	void testSelectAllStoreList() {
		List<StoreEntity> storeList = searchRepository.selectAllStoreList();
		log.info("전국 음식점 리스트 개수 --> " + storeList.size());
		storeList.forEach(store -> {	
			log.info(store);
			log.info("음식점 이름 --> " + store.getBplcNm() + "음식점 번호 --> " + store.getBplcSn());
		});
	}
	
	//맛집 상세 메뉴 리스트
	@Test @Disabled
	void testSelectMenuList() {
		Integer storeId = 43;
		Optional<StoreEntity> storeInfo = storeDetailRepository.selectStoreInfo(storeId);
		
		storeDetailRepository.selectStoreInfo(storeId)
		    .ifPresent(store -> {
		        log.info("매장명: " + store.getBplcNm());
		        log.info("메뉴: " + store.getMenuMap());
	    });
	}
	
}
