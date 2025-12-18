package com.youtaste.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.youtaste.domain.entity.HistoryEntity;

public interface HistoryRepository extends JpaRepository<HistoryEntity, Integer>{

}
