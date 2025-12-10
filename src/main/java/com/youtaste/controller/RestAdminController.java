package com.youtaste.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.youtaste.domain.entity.NoticeEntity;
import com.youtaste.domain.entity.ReportEntity;
import com.youtaste.service.NoticeService;
import com.youtaste.service.ReportService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/youtaste")
public class RestAdminController {

    private final ReportService reportService;
    private final NoticeService noticeService;

    @GetMapping("/reports")
    public List<ReportEntity> findAllReports() {
        return reportService.findAll(); // 엔티티 그대로 반환
    }
    
    @PostMapping("/reports")
    public ResponseEntity<ReportEntity> createReport(@RequestBody ReportEntity report) {
        ReportEntity savedReport = reportService.save(report);
        return ResponseEntity.ok(savedReport);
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
}

	
//	@PostMapping("/")
//	public ResponseEntity< Days > saveDays (@RequestBody DaysDTO daysDto){
//		//service
//		Days saved = daysService.saveDay(daysDto);
//		
//		//response
//		ResponseEntity<Days> entity = ResponseEntity
//													.ok()
//													.contentType(MediaType.APPLICATION_JSON)
//													.body(saved);
//		
//		return entity;
//	}
//	
//	@DeleteMapping(value = "/{id}")
//	public ResponseEntity<Void> deleteWordById(@PathVariable("id") int id){
//		
//		//service
//		daysService.removeWordById(id);
//		
//		//response
//													
//		return ResponseEntity.ok().build();
//	}
//	
	
	
	
	
	
	
	

