package com.youtaste.service;

import java.util.List;
import java.util.Optional;

import com.youtaste.domain.dto.RegionListDTO;
import com.youtaste.domain.entity.NoticeEntity;
import com.youtaste.domain.entity.RegionEntity;
import com.youtaste.domain.entity.StoreCategoryEntity;

public interface SearchService {
	
	//음식 카테고리 리스트
	public List<StoreCategoryEntity> findAll(); 
	
	//시도 리스트
	public List<RegionListDTO.SidoSummary> selectSidoList();
	
	//시군구 리스트
	public List<RegionListDTO.SggSummary> selectSggList();
	
	//동 리스트
	public List<RegionListDTO.DongSummary> selectDongList();
}
