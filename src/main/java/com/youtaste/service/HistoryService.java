package com.youtaste.service;

import java.util.List;
import java.util.Optional;

import com.youtaste.domain.entity.HistoryEntity;

public interface HistoryService {
	public List<HistoryEntity> findAll();

	public Optional<HistoryEntity> findById(int userSn);

	HistoryEntity save(HistoryEntity history);

	void delete(int bplcSn);

	
}
