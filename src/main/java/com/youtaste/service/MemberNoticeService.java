package com.youtaste.service;

import java.util.List;

import com.youtaste.domain.entity.MemberNoticeEntity;

public interface MemberNoticeService {
    MemberNoticeEntity save(MemberNoticeEntity notice);
    List<MemberNoticeEntity> findByUserSn(Integer userSn);
}
