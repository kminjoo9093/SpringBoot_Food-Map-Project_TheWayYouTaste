package com.youtaste.repository;

import java.util.List;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.youtaste.domain.entity.ReportEntity;

import lombok.extern.log4j.Log4j2;

@SpringBootTest
@Log4j2
class ReportRepositoryTests {
	
	@Autowired
	ReportRepository reportRepository;
	
	@Test @Disabled
	void testSelectAllDays() {
		List<ReportEntity> list = reportRepository.findAll();
		
		log.info(">>> 게시글 수 = {}", list.size());
		
		for( ReportEntity report : list) {
			log.info(">>> title = {}"
					 , report.getDclrTtl());
		}
	}
}
