package com.youtaste.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.youtaste.domain.entity.MemberNoticeEntity;
import com.youtaste.repository.MemberNoticeRepository;
import com.youtaste.service.MemberNoticeService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MemberNoticeServiceImpl implements MemberNoticeService {

    private final MemberNoticeRepository memberNoticeRepository;

    @Override
    public MemberNoticeEntity save(MemberNoticeEntity notice) {
        return memberNoticeRepository.save(notice);
    }

    @Override
    public List<MemberNoticeEntity> findByUserSn(Integer userSn) {
        return memberNoticeRepository.findByUserSn(userSn);
    }
}
