package com.youtaste.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.youtaste.domain.entity.HistoryEntity;
import com.youtaste.domain.entity.MemberNoticeEntity;
import com.youtaste.domain.entity.RegionEntity;
import com.youtaste.repository.MemberNoticeRepository;
import com.youtaste.repository.RegionRepository;
import com.youtaste.service.MemberNoticeService;
import com.youtaste.service.RegionService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RegionServiceImpl implements RegionService {

    private final RegionRepository regionRepository;

    @Override
    @Transactional
    public void processRegionFromHistory(HistoryEntity h) {
        String sidoCode = h.getStdgCtpvCd(); // 48
        String sggCode  = h.getSggCd();      // 48125 or 48170
        String bcode    = h.getStdgCd();     // 4812515800

        // 시도 명칭이 "경상남도"로 들어올 경우 "경남"으로 줄임
        String sidoNm = h.getCtpvNm();
        if (sidoNm != null && sidoNm.length() > 2) {
            sidoNm = sidoNm.substring(0, 2); 
        }

        String sggNm  = h.getSggNm();        // 창원시 마산회원구 or 진주시
        String emdNm  = h.getSttyEmdNm();    // 합성동 or 대안동

        /* 1. 구가 있는 도시(창원시 등)인 경우에만 '시 전체' 데이터 생성 */
        if (sggNm != null && sggNm.contains(" ")) {
            String cityName = sggNm.split(" ")[0]; // "창원시"
            String cityCode4 = sggCode.substring(0, 4); 
            String cityCode10 = cityCode4 + "000000";

            insertIfNotExists(
                cityCode10,
                sidoNm,      // "경남"
                cityName,    // "창원시"
                "전체",
                cityCode4,   // 4812
                sidoCode
            );
        }

        /* 2. 실제 동 단위 데이터 생성 (진주시 대안동, 창원시 마산회원구 합성동 등) */
        // 진주시의 경우 여기서 바로 48170 / 대안동 형태로 저장됨
        insertIfNotExists(
            bcode,
            sidoNm,      // "경남"
            sggNm,       // "창원시 마산회원구" 또는 "진주시"
            emdNm,       // "합성동" 또는 "대안동"
            sggCode,     // 48125 또는 48170
            sidoCode
        );
    }

    private void insertIfNotExists(String stdgCd, String ctpvNm, String sggNm, String emdNm, String sggCd, String stdgCtpvCd) {
        if (regionRepository.existsById(stdgCd)) return;

        regionRepository.save(
            RegionEntity.builder()
                .stdgCd(stdgCd)
                .ctpvNm(ctpvNm)
                .sggNm(sggNm)
                .stdgEmdNm(emdNm)
                .sggCd(sggCd)
                .stdgCtpvCd(stdgCtpvCd)
                .build()
        );
    }
}
