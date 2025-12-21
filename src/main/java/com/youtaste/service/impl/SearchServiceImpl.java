package com.youtaste.service.impl;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.youtaste.domain.dto.RegionListDTO;
import com.youtaste.domain.dto.RegionListDTO.DongSummary;
import com.youtaste.domain.dto.RegionListDTO.SggSummary;
import com.youtaste.domain.dto.RegionListDTO.SidoSummary;
import com.youtaste.domain.dto.SearchStoreDTO;
import com.youtaste.domain.entity.StoreCategoryEntity;
import com.youtaste.domain.entity.StoreEntity;
import com.youtaste.repository.RegionListRepository;
import com.youtaste.repository.SearchRepository;
import com.youtaste.repository.StoreCategoryRepository;
import com.youtaste.service.SearchService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SearchServiceImpl implements SearchService{
	
	private final StoreCategoryRepository storeCategoryRepository;
	private final RegionListRepository regionListRepository;
	private final SearchRepository searchRepository;
	
	private List<SearchStoreDTO> dtoList(List<StoreEntity> entities) {
	    List<SearchStoreDTO> list = new ArrayList<>();
	    for (StoreEntity entity : entities) {
	        // Entity → DTO 변환
	        SearchStoreDTO dto = SearchStoreDTO.fromEntity(entity);
	        // 좌표 없는 데이터는 스킵
	        if (dto == null) {
	            continue;
	        }
	        list.add(dto);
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
		
		List<SearchStoreDTO> storeDtoList = new ArrayList<>();
		
		for(StoreEntity entity : storeEntityList) {
			SearchStoreDTO storeDto = new SearchStoreDTO();
			
			storeDto.setBplcSn(entity.getBplcSn()); //사업장 일련번호			
			storeDto.setAddress(entity.getRoadNmAddr() + entity.getDaddr()); //도로명 + 상세주소
			storeDto.setBplcNm(entity.getBplcNm()); // 매장명
		    storeDto.setBgngTm(entity.getBgngTm().substring(0,2) + ":" + entity.getBgngTm().substring(2)); // 영업 시작 시간 (HHmmss -> HH:mm)
		    storeDto.setDdlnTm(entity.getDdlnTm().substring(0,2) + ":" + entity.getDdlnTm().substring(2)); // 영업 종료 시간 (HHmmss -> HH:mm)
		    storeDto.setBplcPhoto(entity.getBplcPhoto());// 가게 사진
		    storeDto.setLat(entity.getLat()); //위도
		    storeDto.setLot(entity.getLot()); //경도
		    storeDto.setStdgCd(entity.getStdgCd()); // 법정동 코드
		    storeDto.setAvg(entity.getAvg()); //평점
		    storeDto.setStdgCtpvCd(entity.getStdgCtpvCd()); //시도 코드
		    //private String amtySrvc; // 편의사항
		    storeDto.setSggCd(entity.getSggCd()); //시군구코드
		    //매장카테고리명
		    if (entity.getStoreCat() != null) {
		        // entity.getStoreCat()까지는 객체이므로, 그 안의 실제 이름(getCatNm)을 호출
		        storeDto.setStoreCatName(entity.getStoreCat().getCatNm()); 
		    }
		    
		    storeDtoList.add(storeDto);
		}
		
		return storeDtoList;
	}
	
	//맛집 리스트(동 기반)
	@Override
	public List<SearchStoreDTO> selectStoreListByDong(String dongCd) {
		List<StoreEntity> storeEntityList = searchRepository.selectStoreListByDong(dongCd);
		
		List<SearchStoreDTO> storeDtoList = new ArrayList<>();
		
		for(StoreEntity entity : storeEntityList) {
			SearchStoreDTO storeDto = new SearchStoreDTO();
			
			storeDto.setBplcSn(entity.getBplcSn()); //사업장 일련번호			
			storeDto.setAddress(entity.getRoadNmAddr() + entity.getDaddr()); //도로명 + 상세주소
			storeDto.setBplcNm(entity.getBplcNm()); // 매장명
		    storeDto.setBgngTm(entity.getBgngTm().substring(0,2) + ":" + entity.getBgngTm().substring(2)); // 영업 시작 시간 (HHmmss -> HH:mm)
		    storeDto.setDdlnTm(entity.getDdlnTm().substring(0,2) + ":" + entity.getDdlnTm().substring(2)); // 영업 종료 시간 (HHmmss -> HH:mm)

		    //private String bplcTelno; // 전화번호
		    //private int storeCatNo; // 매장 카테고리 번호
		    
		    storeDto.setBplcPhoto(entity.getBplcPhoto());// 가게 사진
		    storeDto.setLat(entity.getLat()); //위도
		    storeDto.setLot(entity.getLot()); //경도
		    storeDto.setStdgCd(entity.getStdgCd()); // 법정동 코드
		    storeDto.setAvg(entity.getAvg()); //평점
		    storeDto.setStdgCtpvCd(entity.getStdgCtpvCd()); //시도 코드
		    //private String amtySrvc; // 편의사항
		    storeDto.setSggCd(entity.getSggCd()); //시군구코드
		    //매장카테고리명
		    if (entity.getStoreCat() != null) {
		        // entity.getStoreCat()까지는 객체이므로, 그 안의 실제 이름(getCatNm)을 호출
		        storeDto.setStoreCatName(entity.getStoreCat().getCatNm()); 
		    }
		    
		    storeDtoList.add(storeDto);
		}
		
		return storeDtoList;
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
			
			List<SearchStoreDTO> storeDtoList = new ArrayList<>();
			
			for(StoreEntity entity : storeEntityList) {
				SearchStoreDTO storeDto = new SearchStoreDTO();
				
				storeDto.setBplcSn(entity.getBplcSn()); //사업장 일련번호			
				storeDto.setAddress(entity.getRoadNmAddr() + entity.getDaddr()); //도로명 + 상세주소
				storeDto.setBplcNm(entity.getBplcNm()); // 매장명
			    storeDto.setBgngTm(entity.getBgngTm().substring(0,2) + ":" + entity.getBgngTm().substring(2)); // 영업 시작 시간 (HHmmss -> HH:mm)
			    storeDto.setDdlnTm(entity.getDdlnTm().substring(0,2) + ":" + entity.getDdlnTm().substring(2)); // 영업 종료 시간 (HHmmss -> HH:mm)

			    //private String bplcTelno; // 전화번호
			    //private int storeCatNo; // 매장 카테고리 번호
			    
			    storeDto.setBplcPhoto(entity.getBplcPhoto());// 가게 사진
			    storeDto.setLat(entity.getLat()); //위도
			    storeDto.setLot(entity.getLot()); //경도
			    storeDto.setStdgCd(entity.getStdgCd()); // 법정동 코드
			    storeDto.setAvg(entity.getAvg()); //평점
			    storeDto.setStdgCtpvCd(entity.getStdgCtpvCd()); //시도 코드
			    //private String amtySrvc; // 편의사항
			    storeDto.setSggCd(entity.getSggCd()); //시군구코드
			    //매장카테고리명
			    if (entity.getStoreCat() != null) {
			        // entity.getStoreCat()까지는 객체이므로, 그 안의 실제 이름(getCatNm)을 호출
			        storeDto.setStoreCatName(entity.getStoreCat().getCatNm()); 
			    }
			    
			    storeDtoList.add(storeDto);
			}
			
			return storeDtoList;
		}

		//맛집 리스트(전국)
		@Override
		public List<SearchStoreDTO> selectAllStoreList() {
			List<StoreEntity> storeEntityList = searchRepository.selectAllStoreList();
			
			List<SearchStoreDTO> storeDtoList = new ArrayList<>();
			
			for(StoreEntity entity : storeEntityList) {
			SearchStoreDTO storeDto = new SearchStoreDTO();
			
			storeDto.setBplcSn(entity.getBplcSn()); //사업장 일련번호			
			storeDto.setAddress(entity.getRoadNmAddr() + entity.getDaddr()); //도로명 + 상세주소
			storeDto.setBplcNm(entity.getBplcNm()); // 매장명
			storeDto.setBgngTm(entity.getBgngTm().substring(0,2) + ":" + entity.getBgngTm().substring(2)); // 영업 시작 시간 (HHmmss -> HH:mm)
			storeDto.setDdlnTm(entity.getDdlnTm().substring(0,2) + ":" + entity.getDdlnTm().substring(2)); // 영업 종료 시간 (HHmmss -> HH:mm)
			
			//private String bplcTelno; // 전화번호
			//private int storeCatNo; // 매장 카테고리 번호
			
			storeDto.setBplcPhoto(entity.getBplcPhoto());// 가게 사진
			storeDto.setLat(entity.getLat()); //위도
			storeDto.setLot(entity.getLot()); //경도
			storeDto.setStdgCd(entity.getStdgCd()); // 법정동 코드
			storeDto.setAvg(entity.getAvg()); //평점
			storeDto.setStdgCtpvCd(entity.getStdgCtpvCd()); //시도 코드
			//private String amtySrvc; // 편의사항
			storeDto.setSggCd(entity.getSggCd()); //시군구코드
			//매장카테고리명
			if (entity.getStoreCat() != null) {
			// entity.getStoreCat()까지는 객체이므로, 그 안의 실제 이름(getCatNm)을 호출
			storeDto.setStoreCatName(entity.getStoreCat().getCatNm()); 
			}
			
			storeDtoList.add(storeDto);
			}
			
			return storeDtoList;
		}
}
