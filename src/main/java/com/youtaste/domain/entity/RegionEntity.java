package com.youtaste.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "REGION")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegionEntity {

    @Id
    @Column(name = "STDG_CD", columnDefinition = "CHAR(10)", nullable = false)
    private String stdgCd;   // 지역 코드 (PK)

    @Column(name = "CTPV_NM", length = 40, nullable = false)
    private String ctpvNm;   // 시도명

    @Column(name = "SGG_NM", length = 40, nullable = false)
    private String sggNm;    // 시군구명

    @Column(name = "STTY_EMD_NM", length = 40, nullable = false)
    private String stdgEmdNm; // 법정 읍면동명

    @Column(name = "SGG_CD", columnDefinition = "CHAR(5)", nullable = false)
    private String sggCd;    // 시군구 코드

    @Column(name = "STDG_CTPV_CD", columnDefinition = "CHAR(2)", nullable = false)
    private String stdgCtpvCd; // 시도 코드
}
