package com.youtaste.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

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

	@Override
	public List<StoreCategoryEntity> findAll() {
		return storeCategoryRepository.findAll();
	}

	@Override
	public List<SidoSummary> selectSidoList() {
		return regionListRepository.selectSidoList();
	}

	@Override
	public List<SggSummary> selectSggList() {
		return regionListRepository.selectSggList();
	}

	@Override
	public List<DongSummary> selectDongList() {
		return regionListRepository.selectDongList();
	}
}
