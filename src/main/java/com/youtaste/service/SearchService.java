package com.youtaste.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.data.repository.query.Param;

import com.youtaste.domain.dto.RegionListDTO;
import com.youtaste.domain.dto.RegionListDTO.SggSummary;
import com.youtaste.domain.dto.SearchStoreDTO;
import com.youtaste.domain.dto.StoreDetailDTO;
import com.youtaste.domain.entity.NoticeEntity;
import com.youtaste.domain.entity.RegionEntity;
import com.youtaste.domain.entity.StoreCategoryEntity;
import com.youtaste.domain.entity.StoreEntity;

public interface SearchService {
	
	//음식 카테고리 리스트
	public List<StoreCategoryEntity> findAll(); 
	
	//시도 리스트
	public List<RegionListDTO.SidoSummary> selectSidoList();
	
	//시군구 리스트(시도 기반)
	//public List<RegionListDTO.SggSummary> selectSggList();
	public List<RegionListDTO.SggSummary> selectSggList(String sidoCd);
	
	//동 리스트(시군구 기반)
	//public Map<String, Object> selectDongList(String sggCd);
	public List<RegionListDTO.DongSummary> selectDongList(String sggCd);
	
	//맛집 리스트(시군구&사용자 위치 기반)
	public List<SearchStoreDTO> selectStoreListBySgg(String sggCd);
	
	//맛집 리스트(시도 기반)
	public List<SearchStoreDTO> selectStoreListBySido(String sidoCd);
	
	//맛집 리스트(동 기반)
	public List<SearchStoreDTO> selectStoreListByDong(String dongCd);
	
	//맛집 리스트(지도 남서, 북동 좌표 기반)
	public List<SearchStoreDTO> selectStoreListByPosition(
															BigDecimal swMinLat,
															BigDecimal neMaxLat,
															BigDecimal swMinLng,
															BigDecimal neMaxLng
														);
	//맛집 리스트(전국)
	public List<SearchStoreDTO> selectAllStoreList();
	
	//맛집 상세정보
	public StoreDetailDTO findStoreInfo(Integer storeId);
	//public Optional<StoreEntity> findStoreInfo(Integer storeId);

	public List<SearchStoreDTO> selectStoreListByKeyword(String name);
	
	

}
