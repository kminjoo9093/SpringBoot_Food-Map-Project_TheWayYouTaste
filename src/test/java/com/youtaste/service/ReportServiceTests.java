package com.youtaste.service;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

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
	
	@Test //@Disabled
	void testSelectAllhistorys() {
		List<HistoryEntity> list = historyService.findAll();
		
		log.info(">>> 게시글 수 = {}", list.size());
		
		
	}

	
//	@Test @Disabled
//	@Transactional
//	@Rollback(false) //test후에도 데이터를 남기는 설정 
//	void testSaveDays() {
//		DaysDTO day = DaysDTO.builder()
//						//.id(2) 자동증가 시퀀스라 일정한값을 지정해주면안됨.
//						.day(6)
//						.build();
//		
//		//log.info(day);
//		Days saved = daysService.saveDay(day);
//		log.info(">> 저장된 saved - " + saved);
//	}
//	
//	@Test @Disabled
//	@Transactional
//	@Rollback(false) //test후에도 데이터를 남기는 설정 
//	void testUpdateMethodPut() {
//		Days day = Days.builder()
//						.id(1) //자동증가 시퀀스라 일정한값을 지정해주면안됨.
//						.day(4)
//						.build();
//		
//		log.info(day);
//		//Days saved = daysService.save(day);
//		//log.info(">> 저장된 saved - " + saved);
//	}
//	
//	@Test @Disabled
//	@Transactional
//	@Rollback(false)
//	void testRemoveWordById() {
//		int id = 5;
//		daysService.removeWordById(id);
//		log.info("removed id");
//		
//	}	
//	

}
