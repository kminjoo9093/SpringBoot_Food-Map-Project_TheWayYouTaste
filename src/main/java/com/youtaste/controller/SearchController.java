package com.youtaste.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.youtaste.domain.dto.RegionListDTO;
import com.youtaste.domain.dto.SearchStoreDTO;
import com.youtaste.domain.dto.StoreDetailDTO;
import com.youtaste.domain.entity.StoreCategoryEntity;
import com.youtaste.service.SearchService;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@RestController
@RequiredArgsConstructor
@RequestMapping("/youtaste")
@Log4j2
public class SearchController {
	
	private final SearchService searchService;
	
	//카테고리 리스트
	@GetMapping("/search")
	public List<StoreCategoryEntity> findAllCategories() {
        return searchService.findAll(); // 엔티티 그대로 반환
    }
	
	//시도 리스트
	@GetMapping("/search/sido")
	public List<RegionListDTO.SidoSummary> getAllSidoList() {
        return searchService.selectSidoList(); 
    }
	
	//시군구 리스트(시도 기반)
	@GetMapping("/search/sgg")
	public List<RegionListDTO.SggSummary> getAllSggList(@RequestParam("sidoCd") String sidoCd) {
        return searchService.selectSggList(sidoCd); 
    }
	
	//동 리스트(시군구 기반)
	@GetMapping("/search/dong")
	public List<RegionListDTO.DongSummary> getAllDongList(@RequestParam("sggCd") String sggCd) {
        return searchService.selectDongList(sggCd); 
    }
	
	//맛집 리스트(시군구 기반)
	@GetMapping("/search/store/sgg")
	public List<SearchStoreDTO> getStoreListBySgg(@RequestParam("sggCd") String sggCd) {
		return searchService.selectStoreListBySgg(sggCd);
	}
	
	//맛집 리스트(시도 기반)
	@GetMapping("/search/store/sido")
	public List<SearchStoreDTO> getStoreListBySido(@RequestParam("sidoCd") String sidoCd) {
		return searchService.selectStoreListBySido(sidoCd);
	}
	
	//맛집 리스트(동 기반)
	@GetMapping("/search/store/dong")
	public List<SearchStoreDTO> getStoreListByDong(@RequestParam("dongCd") String dongCd) {
		return searchService.selectStoreListByDong(dongCd);
	}
	
	//맛집 리스트(지도 남서, 북동 좌표 기반)
	@GetMapping("/search/store/position")
	public List<SearchStoreDTO> getStoreListByPosition(
														@RequestParam("swMinLat") BigDecimal swMinLat,
														@RequestParam("neMaxLat") BigDecimal neMaxLat,
														@RequestParam("swMinLng") BigDecimal swMinLng,
														@RequestParam("neMaxLng") BigDecimal neMaxLng
													) {
		return searchService.selectStoreListByPosition(swMinLat, neMaxLat, swMinLng, neMaxLng);
	}
	
	//맛집 리스트(전국)
	@GetMapping("/search/store/all")
	public List<SearchStoreDTO> getAllStoreList() {
		return searchService.selectAllStoreList();
	}
	
	
	
	//맛집 상세정보
	@GetMapping("/search/store/detail")
	public StoreDetailDTO findStoreInfo(@RequestParam("storeId") Integer storeId){
		return searchService.findStoreInfo(storeId);
	}
	
	// 맛집 검색(식당명 기반)
	@GetMapping("/search/store/keyword")
	public List<SearchStoreDTO> getStoreListByKeyword(@RequestParam("name") String name) {
	    log.info("검색어 기반 맛집 조회: {}", name);
	    return searchService.selectStoreListByKeyword(name);
	}
}

