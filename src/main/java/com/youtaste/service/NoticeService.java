package com.youtaste.service;

import java.util.List;

import com.youtaste.domain.entity.NoticeEntity;


public interface NoticeService {
	public List<NoticeEntity> findAll(); 
	NoticeEntity save(NoticeEntity notice);
}
