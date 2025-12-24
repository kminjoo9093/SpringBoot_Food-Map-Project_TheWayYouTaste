package com.youtaste.controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.youtaste.domain.entity.NoticeEntity;
import com.youtaste.domain.entity.ReportEntity;
import com.youtaste.domain.entity.StoreEntity;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.youtaste.domain.entity.HistoryEntity;
import com.youtaste.domain.entity.MemberNoticeEntity;
import com.youtaste.domain.entity.MenuEntity;
import com.youtaste.service.NoticeService;
import com.youtaste.service.RegionService;
import com.youtaste.service.ReportService;
import com.youtaste.service.StoreService;
import com.youtaste.service.HistoryService;
import com.youtaste.service.MemberNoticeService;
import com.youtaste.service.MenuService;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@RestController
@RequiredArgsConstructor
@RequestMapping("/youtaste")
@Log4j2
public class RestAdminController {

    private final ReportService reportService;
    private final NoticeService noticeService;
    private final MemberNoticeService memberNoticeService;
    private final HistoryService historyService;
    private final StoreService storeService;
    private final RegionService regionService;
    private final MenuService menuService;

    @GetMapping("/reports")
    public List<ReportEntity> findAllReports() {
        return reportService.findAll(); // 엔티티 그대로 반환
    }
    
    @PostMapping("/reports")
    public ResponseEntity<ReportEntity> createReport(@RequestBody ReportEntity report) {
        ReportEntity savedReport = reportService.save(report);
        return ResponseEntity.ok(savedReport);
    }
    
    @PutMapping("/reports/{dclrSn}")
    public ResponseEntity<?> updateReportStatus(
            @PathVariable("dclrSn") Integer dclrSn,
            @RequestBody NoticeEntity updateData) {

        return reportService.findById(dclrSn)
                .map(report -> {

                    report.setPrcsYn(updateData.getPrcsYn()); // 신고 상태 업데이트
                    reportService.save(report);

                    if ("Y".equals(updateData.getPrcsYn())) {
                        NoticeEntity notice = NoticeEntity.builder()
                                .userSn(report.getUserSn())
                                .notiTtl(updateData.getNotiTtl()) // React에서 입력한 제목
                                .notiCn(updateData.getNotiCn())   // React에서 입력한 내용
                                .prcsRegYmd(LocalDateTime.now())
                                .prcsYn("Y")
                                .dclrCatNo(report.getDclrCatNo())
                                .build();
                        noticeService.save(notice);
                    }

                    if ("N".equals(updateData.getPrcsYn())) {
                        MemberNoticeEntity userNotice = MemberNoticeEntity.builder()
                                .userSn(report.getUserSn())
                                .prcsYn("N")
                                .notiTtl(updateData.getNotiTtl())
                                .notiCn(updateData.getNotiCn())
                                .build();
                        memberNoticeService.save(userNotice);
                    }

                    return ResponseEntity.ok(report);
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PutMapping("/register/{bplcSn}")
    @Transactional
    public ResponseEntity<?> updateRegisterStatus(
    		@PathVariable("bplcSn") Integer bplcSn,
            @RequestBody NoticeEntity updateData) {

        return historyService.findById(bplcSn)
            .map(history -> {
            	ObjectMapper objectMapper = new ObjectMapper();
                // 승인 처리
                if ("Y".equals(updateData.getPrcsYn())) {
                	
                	regionService.processRegionFromHistory(history);

                    //  history > store 저장
                    StoreEntity store = StoreEntity.builder()
                        .userSn(history.getUserSn())
                        .brno(history.getBrno())
                        .bplcNm(history.getBplcNm())
                        .bplcTelno(history.getBplcTelno())
                        .roadNmAddr(history.getRoadNmAddr())
                        .rprsvNm(history.getRprsvNm())
                        .bplcTelno(history.getBplcTelno())
                        .stdgCd(history.getStdgCd())
                        .stdgCtpvCd(history.getStdgCtpvCd())
                        .sggCd(history.getSggCd())
                        .daddr(history.getDaddr())
                        .bgngTm(history.getBgngTm())
                        .userReg(history.getUserReg())
                        .bzmnReg(history.getBzmnReg())
                        .ddlnTm(history.getDdlnTm())
                        .lat(updateData.getLat())   // 추가
                        .lot(updateData.getLot())
                        .storeCatNo(history.getStoreCatNo())
                        .bplcPhoto(history.getBplcPhoto())
                        .certPhoto(history.getCertPhoto())
                        .amtySrvc(history.getAmtySrvc())
                        .build();

                    StoreEntity savedStore = storeService.save(store);

                    //  관리자 공지사항 저장 (가게 등록)
                    NoticeEntity notice = NoticeEntity.builder()
                        .userSn(history.getUserSn())
                        .notiTtl(updateData.getNotiTtl())
                        .notiCn(updateData.getNotiCn())
                        .prcsRegYmd(LocalDateTime.now())
                        .prcsYn("Y")
                        .dclrCatNo(6) //  가게 등록
                        .build();

                    noticeService.save(notice);
                    
                 // 메뉴 저장 
                    // History에 저장된 "["메뉴1","메뉴2"]" 형태의 문자열을 List로 변환
                    try {
                    List<String> menuNames = objectMapper.readValue(history.getMenuNm1(), new TypeReference<List<String>>(){});
                    List<String> menuPrices = objectMapper.readValue(history.getMenuPrc1(), new TypeReference<List<String>>(){});

                    // 메뉴 개수만큼 반복하며 개별 저장
                    for (int i = 0; i < menuNames.size(); i++) {
                        MenuEntity menu = MenuEntity.builder()
                            .bplcSn(savedStore.getBplcSn()) // 가게 일련번호
                            .menuNm(menuNames.get(i))     // 리스트에서 하나씩 꺼냄
                            .menuPrc(Integer.parseInt(menuPrices.get(i))) // 문자열 가격을 숫자로 변환
                            .build();
                        
                        // menuService가 있다면 사용, 없다면 레포지토리를 통해 저장
                        menuService.save(menu); 
                    }
                }catch(JsonProcessingException e) {
                    log.error("메뉴 데이터 파싱 실패: {}", e.getMessage());
                    return ResponseEntity.status(500).body(Map.of("message", "메뉴 데이터 형식이 올바르지 않습니다."));
                }
                    historyService.delete(history.getBplcSn());

                    return ResponseEntity.ok(Map.of("message", "승인 처리 완료"));
                }

                //  반려 처리
                if ("N".equals(updateData.getPrcsYn())) {

                    MemberNoticeEntity userNotice = MemberNoticeEntity.builder()
                        .userSn(history.getUserSn())
                        .prcsYn("N")
                        .notiTtl(updateData.getNotiTtl())
                        .notiCn(updateData.getNotiCn())
                        .build();

                    memberNoticeService.save(userNotice);
                    
                    historyService.delete(history.getBplcSn());

                    return ResponseEntity.ok( Map.of("message", "반려 처리 완료"));
                }

                return ResponseEntity.badRequest().body("잘못된 처리 상태값");

            })
            .orElse(ResponseEntity.notFound().build());
    }
 
    
    
    
    @GetMapping("/register-admin")
    public List<HistoryEntity> findAllHistory(){
		return historyService.findAll();	
    }
    @GetMapping("/register-admin/{userSn}")
    public HistoryEntity getHistory(@PathVariable int userSn) {
        return historyService.findById(userSn)
                .orElseThrow(() -> new RuntimeException("데이터 없음"));
    }
    
    @GetMapping("/member-notices")
    public List<MemberNoticeEntity> findUserNotices(@RequestParam("userSn") Integer userSn) {
        return memberNoticeService.findByUserSn(userSn);
    }
    
    @PostMapping("/member-notices")
    public ResponseEntity<MemberNoticeEntity> createUserNotice(@RequestBody MemberNoticeEntity memberNotice) {
        MemberNoticeEntity savedNotice = memberNoticeService.save(memberNotice);
        return ResponseEntity.ok(savedNotice);
    }
    
    @GetMapping("/notice")
    public List<NoticeEntity> findAllNotices() {
        return noticeService.findAll(); // 엔티티 그대로 반환
    }
    
    @PostMapping("/notice")
    public ResponseEntity<NoticeEntity> createNotice(@RequestBody NoticeEntity notice) {
    	NoticeEntity savedNotice = noticeService.save(notice);
        return ResponseEntity.ok(savedNotice);
    }
    
    @DeleteMapping("/notice/{notiSn}")
    public ResponseEntity<?> deleteNotice(@PathVariable("notiSn") Integer notiSn) {

        return noticeService.findById(notiSn)
                .map(notice -> {
                    noticeService.delete(notiSn);
                    return ResponseEntity.ok("삭제 완료");
                })
                .orElse(ResponseEntity.notFound().build());
    }
    
}


	
	
	
	
	
	
	

