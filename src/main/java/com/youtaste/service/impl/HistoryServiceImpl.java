package com.youtaste.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.youtaste.domain.entity.HistoryEntity;
import com.youtaste.domain.entity.ReportEntity;
import com.youtaste.repository.HistoryRepository;
import com.youtaste.repository.ReportRepository;
import com.youtaste.service.HistoryService;
import com.youtaste.service.ReportService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HistoryServiceImpl implements HistoryService {

	private final HistoryRepository historyRepository;

	@Override
	public List<HistoryEntity> findAll() {
		return historyRepository.findAll();
	}

	@Override
	public Optional<HistoryEntity> findById(int userSn) {
		return historyRepository.findById(userSn);
	}

	@Override
	public HistoryEntity save(HistoryEntity history) {
		return historyRepository.save(history);
	}

	@Override
	public void delete(int bplcSn) {
		historyRepository.deleteById(bplcSn);
	}

	

}
