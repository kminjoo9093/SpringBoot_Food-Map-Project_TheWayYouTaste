package com.youtaste.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.youtaste.domain.entity.NoticeEntity;
import com.youtaste.repository.NoticeRepository;
import com.youtaste.service.NoticeService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NoticeServiceImpl implements NoticeService {

	private final NoticeRepository noticeRepository;

	@Override
	public List<NoticeEntity> findAll() {
		return noticeRepository.findAll();
	}

	@Override
	public NoticeEntity save(NoticeEntity notice) {
		return noticeRepository.save(notice);
	}

	@Override
	public Optional<NoticeEntity> findById(Integer id) {
		return noticeRepository.findById(id);
	}

	@Override
	public void delete(Integer notiSn) {
		noticeRepository.deleteById(notiSn);
		
	}


}
