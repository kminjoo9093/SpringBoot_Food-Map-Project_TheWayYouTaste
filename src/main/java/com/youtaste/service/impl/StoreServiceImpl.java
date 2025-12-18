package com.youtaste.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.youtaste.domain.entity.HistoryEntity;
import com.youtaste.domain.entity.ReportEntity;
import com.youtaste.domain.entity.StoreEntity;
import com.youtaste.repository.HistoryRepository;
import com.youtaste.repository.ReportRepository;
import com.youtaste.repository.StoreRepository;
import com.youtaste.service.HistoryService;
import com.youtaste.service.ReportService;
import com.youtaste.service.StoreService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StoreServiceImpl implements StoreService {

	private final StoreRepository storeRepository;

	@Override
	public Optional<StoreEntity> findById(int bplcSn) {
		return storeRepository.findById(bplcSn);
	}

	@Override
	public StoreEntity save(StoreEntity store) {
		return storeRepository.save(store);
	}

	@Override
	public Optional<StoreEntity> findByBrno(String brno) {
		return storeRepository.findByBrno(brno);
	}

}
