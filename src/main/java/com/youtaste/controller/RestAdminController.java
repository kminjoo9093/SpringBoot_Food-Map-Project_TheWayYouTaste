package com.youtaste.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.ResponseEntity;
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
import com.youtaste.domain.entity.HistoryEntity;
import com.youtaste.domain.entity.MemberNoticeEntity;
import com.youtaste.service.NoticeService;
import com.youtaste.service.ReportService;
import com.youtaste.service.HistoryService;
import com.youtaste.service.MemberNoticeService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/youtaste")
public class RestAdminController {

    private final ReportService reportService;
    private final NoticeService noticeService;
    private final MemberNoticeService memberNoticeService;
    private final HistoryService historyService;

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
    @GetMapping("/register-admin")
    public List<HistoryEntity> findAllHistory(){
		return historyService.findAll();	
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


	
	
	
	
	
	
	

