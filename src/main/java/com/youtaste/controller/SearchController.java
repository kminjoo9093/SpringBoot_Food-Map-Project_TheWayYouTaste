package com.youtaste.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.youtaste.domain.dto.RegionListDTO;
import com.youtaste.domain.entity.StoreCategoryEntity;
import com.youtaste.repository.RegionListRepository;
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
}
