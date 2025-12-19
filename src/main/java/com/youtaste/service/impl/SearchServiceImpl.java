package com.youtaste.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.youtaste.domain.dto.RegionListDTO;
import com.youtaste.domain.dto.RegionListDTO.DongSummary;
import com.youtaste.domain.dto.RegionListDTO.SggSummary;
import com.youtaste.domain.dto.RegionListDTO.SidoSummary;
import com.youtaste.domain.entity.StoreCategoryEntity;
import com.youtaste.repository.RegionListRepository;
import com.youtaste.repository.StoreCategoryRepository;
import com.youtaste.service.SearchService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SearchServiceImpl implements SearchService{
	
	private final StoreCategoryRepository storeCategoryRepository;
	private final RegionListRepository regionListRepository;

	//음식 카테고리 리스트
	@Override
	public List<StoreCategoryEntity> findAll() {
		return storeCategoryRepository.findAll();
	}

	//시도 리스트
	@Override
	public List<RegionListDTO.SidoSummary> selectSidoList() {
		return regionListRepository.selectSidoList();
	}

	//시군구 리스트(시도 기반)
	@Override
	public List<RegionListDTO.SggSummary> selectSggList(String sidoCd) {
		return regionListRepository.selectSggList(sidoCd);
	}

	//읍면동 리스트(시군구 기반)
	@Override
	public List<RegionListDTO.DongSummary> selectDongList(String sggCd) {
		
		return regionListRepository.selectDongList(sggCd);
		
		//List<RegionListDTO.DongSummary> tempDongList = regionListRepository.selectDongList(sggCd);
		
//		List<Map<String, String>> dongList = new ArrayList<>();
//		for(RegionListDTO.DongSummary dong : tempDongList) {
//			Map<String, String> map = new HashMap<>();
//			map.put("dongCd", dong.getDgCd());
//			map.put("dongNm", dong.getDgNm());
//			dongList.add(map);
//		}
		
//		Map<String, Object> dongListObj = new HashMap<>();
//		dongListObj.put("sggCd", sggCd);
//		dongListObj.put("dongList", dongList);
//
//		return dongListObj;
	}
}
