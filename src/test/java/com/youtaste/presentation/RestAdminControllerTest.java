package com.youtaste.presentation;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.log4j.Log4j2;

@SpringBootTest
@AutoConfigureMockMvc  
@Log4j2
public class RestAdminControllerTest  {

	@Autowired
	MockMvc mockMvc;
	
	@Test @Disabled
	public void testFindAllReports() throws Exception {
		log.info("--------------------------------------");
		log.info(" >>> Case 1 ");
		
		mockMvc.perform(get("/youtaste/")
				)
				.andExpect(status().isOk())
				.andDo(print())
				;
		log.info("--------------------------------------");
		
		//case2
		log.info(" >>> Case 2 ");
		MvcResult result = mockMvc.perform(get("/youtaste")
								   )
								  .andExpect(status().isOk())
								  .andReturn();
		
		MockHttpServletResponse response = result.getResponse();
		String content = response.getContentAsString();
		
		log.info("status = {}", response.getStatus());
		log.info("ContentType = {}", response.getContentType());
		log.info("body = {}", content);
		log.info("--------------------------------------");
	
	}
	

	
}
