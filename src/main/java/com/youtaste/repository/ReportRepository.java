package com.youtaste.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.youtaste.domain.entity.ReportEntity;

public interface ReportRepository extends JpaRepository<ReportEntity, Integer>{
}
