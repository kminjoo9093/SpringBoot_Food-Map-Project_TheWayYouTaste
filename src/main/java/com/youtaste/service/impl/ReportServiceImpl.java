package com.youtaste.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.youtaste.domain.entity.ReportEntity;
import com.youtaste.repository.ReportRepository;
import com.youtaste.service.ReportService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {

	private final ReportRepository reportRepository;

	@Override
	public List<ReportEntity> findAll() {
		return reportRepository.findAll();
	}

	@Override
	public ReportEntity save(ReportEntity report) {
		// TODO Auto-generated method stub
		return reportRepository.save(report);
	}

	@Override
	public Optional<ReportEntity> findById(Integer id) {
		return reportRepository.findById(id);
	}
	

}
