package com.youtaste.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.youtaste.domain.entity.RegionEntity;

public interface RegionRepository extends JpaRepository<RegionEntity, String> {
}

