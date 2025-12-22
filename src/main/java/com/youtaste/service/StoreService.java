package com.youtaste.service;

import java.util.List;
import java.util.Optional;

import com.youtaste.domain.entity.HistoryEntity;
import com.youtaste.domain.entity.ReportEntity;
import com.youtaste.domain.entity.StoreEntity;


public interface StoreService {
	Optional<StoreEntity> findById(int bplcSn);
	StoreEntity save(StoreEntity store);
	Optional<StoreEntity> findByBrno(String brno);
}
