package com.youtaste.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.youtaste.domain.entity.HistoryEntity;

public interface HistoryRepository extends JpaRepository<HistoryEntity, Integer>{

}
