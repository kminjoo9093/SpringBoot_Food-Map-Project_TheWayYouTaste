package com.youtaste.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;

import com.youtaste.domain.entity.ReportEntity;

import lombok.extern.log4j.Log4j2;

@SpringBootTest
@Log4j2
class ReportRepositoryTests {
	
	@Autowired
	ReportRepository reportRepository;
	
	@Test //@Disabled
	void testSelectAllDays() {
		List<ReportEntity> list = reportRepository.findAll();
		
		log.info(">>> 게시글 수 = {}", list.size());
		
		for( ReportEntity report : list) {
			log.info(">>> title = {}"
					 , report.getDclrTtl());
		}
	}
	
	
//	@Test @Disabled
//	void testSelectById() {
//		Optional <Days> optionalDay = ReportRepository.findById(1);
//		
//		log.info("Days => "+optionalDay.get());
//	}
//	
//	
//	
//	@Test @Disabled
//	@Transactional
//	@Rollback(false) //test후에도 데이터를 남기는 설정 
//	void testSaveDays() {
//		Days day = Days.builder()
//						//.id(2) 자동증가 시퀀스라 일정한값을 지정해주면안됨.
//						.day(1)
//						.build();
//		
//		log.info(day);
//		Days saved = ReportRepository.save(day);
//		log.info(">> 저장된 saved - " + saved);
//	}
//	
//	@Test @Disabled
//	@Transactional
//	@Rollback(false) //test후에도 데이터를 남기는 설정 
//	void testUpdateMethodPut() {
//		Days day = Days.builder()
//						.id(1) //자동증가 시퀀스라 일정한값을 지정해주면안됨.  -> 이건 기존 아이디 1 day 4를 day7로 변경
//						.day(7)
//						.build();
//		
//		log.info(day);
//		Days saved = ReportRepository.save(day);
//		log.info(">> 저장된 saved - " + saved);
//	}
//	
//	@Test @Disabled
//	@Transactional
//	@Rollback(false)
//	void testDeleteById() {
//		ReportRepository.deleteById(6);
//		
//	}	
	

}
