package com.youtaste.service;

import java.util.List;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.youtaste.domain.entity.HistoryEntity;
import com.youtaste.domain.entity.ReportEntity;

import lombok.extern.log4j.Log4j2;

@SpringBootTest
@Log4j2
class ReportServiceTests {
	
	@Autowired
	ReportService reportService;
	
	@Autowired
	HistoryService historyService;
	
	@Test @Disabled
	void testSelectAllReports() {
		List<ReportEntity> list = reportService.findAll();
		
		log.info(">>> 게시글 수 = {}", list.size());
		
		for( ReportEntity report : list) {
			log.info(">>> title = {}"
					 , report.getDclrTtl());
		}
	}
	
	@Test @Disabled
	void testSelectAllhistorys() {
		List<HistoryEntity> list = historyService.findAll();
		log.info(">>> 게시글 수 = {}", list.size());
	}
}
