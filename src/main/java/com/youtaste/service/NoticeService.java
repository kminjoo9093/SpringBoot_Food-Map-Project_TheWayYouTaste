package com.youtaste.service;

import java.util.List;
import java.util.Optional;

import com.youtaste.domain.entity.NoticeEntity;


public interface NoticeService {
	public List<NoticeEntity> findAll(); 
	NoticeEntity save(NoticeEntity notice);
	Optional<NoticeEntity> findById(Integer id);
	void delete(Integer notiSn);
}
