package com.youtaste.domain.entity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Store")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@SequenceGenerator(
        name = "store_seq_generator",
        sequenceName = "STORE_SEQ", // 오라클 시퀀스명
        allocationSize = 1
)
public class StoreEntity {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "store_seq_generator"
    )
    @Column(name = "BPLC_SN", nullable = false, insertable = false, updatable = false) //조인 방지
    private int bplcSn; // 사업장 일련번호

    @Column(name = "USER_SN", nullable = false)
    private int userSn; // 사용자 일련번호

    @Column(name = "BRNO", nullable = false, columnDefinition = "CHAR(10)")
    private String brno; // 사업자 등록번호

    @Column(name = "RPRSV_NM", nullable = false, length = 100)
    private String rprsvNm; // 대표자명

    @Column(name = "ROAD_NM_ADDR", nullable = false, length = 200)
    private String roadNmAddr; // 도로명 주소

    @Column(name = "DADDR", nullable = false, length = 200)
    private String daddr; // 상세주소

    @Column(name = "BPLC_NM", nullable = false, length = 200)
    private String bplcNm; // 매장명

    @Column(name = "BGNG_TM", columnDefinition = "CHAR(6)")
    private String bgngTm; // 영업 시작 시간 (HHmmss)

    @Column(name = "DDLN_TM", columnDefinition = "CHAR(6)")
    private String ddlnTm; // 영업 종료 시간 (HHmmss)

    @Column(name = "STORE_CAT_NO", nullable = false, insertable = false, updatable = false) //조인 방지
    private int storeCatNo; // 매장 카테고리 번호

    @Column(name = "USER_REG")
    private Integer userReg; // 사용자 등록 여부

    @Column(name = "BPLC_TELNO", length = 13)
    private String bplcTelno; // 전화번호

    @Column(name = "CERT_PHOTO", length = 300)
    private String certPhoto; // 인증 사진

    @Column(name = "BPLC_PHOTO", length = 150)
    private String bplcPhoto; // 가게 사진

    @Column(name = "LAT", precision = 6, scale = 4)
    private BigDecimal lat; //위도

    @Column(name = "LOT", precision = 7, scale = 4)
    private BigDecimal lot; //경도

    @Column(name = "BZMN_REG")
    private Integer bzmnReg; // 사업자 등록 여부

    @Column(name = "STDG_CD", nullable = false, columnDefinition = "CHAR(10)")
    private String stdgCd; // 법정동 코드

    @Column(name = "AVG", precision = 2, scale = 1)
    private BigDecimal avg; // 평점
    
    @Column(name = "STDG_CTPV_CD", nullable = false, columnDefinition = "CHAR(2)")
    private String stdgCtpvCd; // 시도 코드
    
    @Column(name = "PRCS_YN", columnDefinition = "CHAR(1)")
    private String prcsYn; //처리 여부
    
    @Column(name = "AMTY_SRVC", length = 50)
    private String amtySrvc; // 편의사항
    
    @Column(name = "SGG_CD", nullable = false, columnDefinition = "CHAR(5)")
    private String sggCd; // 시군구코드

    
    //스토어 카테고리 조인 컬럼 추가
    @ManyToOne(fetch = FetchType.LAZY) // 다대일 관계
    @JoinColumn(name = "STORE_CAT_NO", insertable = true, updatable = true) // 외래키 컬럼명(카테고리 넘버)
    private StoreCategoryEntity storeCat;

	public StoreCategoryEntity getStoreCatName() {
		return this.storeCat;
	}
	
	//메뉴 조인 컬럼 추가
    @OneToMany(fetch = FetchType.LAZY) // 다대일 관계
    @JoinColumn(name = "BPLC_SN", insertable = true, updatable = true) // 외래키 컬럼명(매장번호)
    private List<MenuEntity> menuList = new ArrayList<>();

	public Map<String, Integer> getMenuMap() {
		Map<String, Integer> menuMap = new HashMap<>();
		
	    if(this.menuList == null) {
	    	return menuMap;
	    }
	    
	    for(MenuEntity menu : this.menuList) {
	    	menuMap.put(menu.getMenuNm(), menu.getMenuPrc());
	    }
	    return menuMap;
	}

	// 리뷰 평균
	public void updateAverage(BigDecimal newAvg) {
	    this.avg = newAvg;
	}
}
