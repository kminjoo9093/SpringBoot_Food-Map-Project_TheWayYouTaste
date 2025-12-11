package com.youtaste.service;

import java.util.List;
import java.util.Optional;

import com.youtaste.domain.entity.ReportEntity;


public interface ReportService {
	public List<ReportEntity> findAll(); 
	ReportEntity save(ReportEntity report);
	Optional<ReportEntity> findById(Integer id);
}
