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
        String sggCode  = h.getSggCd();      // 48125
        String bcode    = h.getStdgCd();     // 4812515800

        String sidoNm = h.getCtpvNm();       // 경남
        String sggNm  = h.getSggNm();        // 창원시 마산합포구
        String emdNm  = h.getSttyEmdCd();    // 해운동

        /*시 코드 생성*/
        String cityName = (sggNm != null && !sggNm.isEmpty()) ? sggNm.split(" ")[0] : sidoNm;
        String cityCode5  = sggCode.substring(0, 4); // 48120
        String cityCode10 = cityCode5 + "000000";            // 4810000000

        insertIfNotExists(
                cityCode10,
                sidoNm,
                cityName,
                cityName,     // stdgEmdNm
                cityCode5,
                sidoCode
            );

            // 구 insert (sggNm이 없으면 건너뜀)
            if (sggNm != null && !sggNm.isEmpty()) {
                insertIfNotExists(
                    sggCode + "00000",
                    sidoNm,
                    sggNm,
                    sggNm,
                    sggCode,
                    sidoCode
                );
            }

            // 법정동 insert
            insertIfNotExists(
                bcode,
                sidoNm,
                (sggNm != null && !sggNm.isEmpty()) ? sggNm : cityName,
                emdNm,
                sggCode,
                sidoCode
            );
    }

    /* 공통 insert 메서드 */
    private void insertIfNotExists(
        String stdgCd,
        String ctpvNm,
        String sggNm,
        String emdNm,
        String sggCd,
        String stdgCtpvCd
    ) {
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

