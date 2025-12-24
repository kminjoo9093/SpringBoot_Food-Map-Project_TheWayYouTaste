package com.youtaste.service.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.youtaste.domain.dto.RegionListDTO;
import com.youtaste.domain.dto.RegionListDTO.DongSummary;
import com.youtaste.domain.dto.RegionListDTO.SggSummary;
import com.youtaste.domain.dto.RegionListDTO.SidoSummary;
import com.youtaste.domain.dto.SearchStoreDTO;
import com.youtaste.domain.dto.StoreDetailDTO;
import com.youtaste.domain.entity.StoreCategoryEntity;
import com.youtaste.domain.entity.StoreEntity;
import com.youtaste.repository.RegionListRepository;
import com.youtaste.repository.SearchRepository;
import com.youtaste.repository.StoreCategoryRepository;
import com.youtaste.repository.StoreDetailRepository;
import com.youtaste.repository.StoreRepository;
import com.youtaste.service.SearchService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SearchServiceImpl implements SearchService{
	
	private final StoreCategoryRepository storeCategoryRepository;
	private final RegionListRepository regionListRepository;
	private final SearchRepository searchRepository;
	private final StoreDetailRepository storeDetailRepository;
	private final StoreRepository storeRepository;
		
	private List<SearchStoreDTO> dtoList(List<StoreEntity> entities) {
	    if (entities == null || entities.isEmpty()) return new ArrayList<>();

	    // 1. Sn 리스트 추출
	    List<Integer> snList = entities.stream().map(StoreEntity::getBplcSn).toList();

	    // 2. 리뷰 개수 조회 및 Map 변환 (가게번호 -> 리뷰수)
	    Map<Integer, Long> reviewMap = new HashMap<>();
	    List<Object[]> counts = searchRepository.countReviewsBySnList(snList);
	    for (Object[] row : counts) {
	        reviewMap.put((Integer) row[0], (Long) row[1]);
	    }

	    // 3. DTO 변환 시 리뷰 개수 주입
	    List<SearchStoreDTO> list = new ArrayList<>();
	    for (StoreEntity entity : entities) {
	        SearchStoreDTO dto = SearchStoreDTO.fromEntity(entity);
	        if (dto != null) {
	            dto.setReviewCount(reviewMap.getOrDefault(entity.getBplcSn(), 0L));
	            list.add(dto);
	        }
	    }
	    return list;
	}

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

	//사용자 위치 기반 맛집 목록(시군구 기반)
	@Override
	public List<SearchStoreDTO> selectStoreListBySgg(String sggCd) {
		List<StoreEntity> storeEntityList = searchRepository.selectStoreListBySgg(sggCd);		
		return dtoList(storeEntityList);
		
	}

	//맛집 리스트(시도 기반)
	@Override
	public List<SearchStoreDTO> selectStoreListBySido(String sidoCd) {
		List<StoreEntity> storeEntityList = searchRepository.selectStoreListBySido(sidoCd);
		return dtoList(storeEntityList);
	}
	
	//맛집 리스트(동 기반)
	@Override
	public List<SearchStoreDTO> selectStoreListByDong(String dongCd) {
		List<StoreEntity> storeEntityList = searchRepository.selectStoreListByDong(dongCd);
		
		return dtoList(storeEntityList);
	}
	
	//맛집 리스트(지도 남서,북동 좌표 기반)
		@Override
		public List<SearchStoreDTO> selectStoreListByPosition(  BigDecimal swMinLat,
																BigDecimal neMaxLat,
																BigDecimal swMinLng,
																BigDecimal neMaxLng) {
			List<StoreEntity> storeEntityList 
										= searchRepository.selectStoreListByPosition(
												swMinLat,
												neMaxLat,
												swMinLng,
												neMaxLng
												);
			
			return dtoList(storeEntityList);
		}

		//맛집 리스트(전국)
		@Override
		public List<SearchStoreDTO> selectAllStoreList() {
			List<StoreEntity> storeEntityList = searchRepository.selectAllStoreList();
			
			return dtoList(storeEntityList);
		}

		//맛집 상세정보
		@Override
		public StoreDetailDTO findStoreInfo(Integer storeId) {
			Optional<StoreEntity> entities = storeDetailRepository.selectStoreInfo(storeId);
			
			if(entities.isPresent()) {
				StoreEntity entity = entities.get();
				StoreDetailDTO storeDto = StoreDetailDTO.fromEntity(entity);
				return storeDto;
			}
			
			return null;
		}

		@Override
		public List<SearchStoreDTO> selectStoreListByKeyword(String name) {
		    List<StoreEntity> storeEntityList = storeRepository.findByBplcNmContaining(name);

		    //DTO 변환 및 null 체크
		    return dtoList(storeEntityList);
		}
}
