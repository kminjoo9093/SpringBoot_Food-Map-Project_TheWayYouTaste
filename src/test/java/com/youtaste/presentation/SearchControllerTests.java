package com.youtaste.presentation;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import lombok.extern.log4j.Log4j2;

@SpringBootTest
@AutoConfigureMockMvc  
@Log4j2
public class SearchControllerTests {
	
	@Autowired
	MockMvc mockMvc;
	
	//시도 리스트
	@Test @Disabled
	public void testGetAllSidoList() throws Exception{
		
		MvcResult result = mockMvc.perform(get("/youtaste/search/sido")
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
	
	//시군구 리스트(시도 기반)
	@Test @Disabled
	public void testGetSggList() throws Exception{
		
		String sidoCd = "48";
		
		MvcResult result = mockMvc.perform(get("/youtaste/search/sgg")
											.param("sidoCd", sidoCd)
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
	
	//동 리스트(시군구 기반)
	@Test @Disabled
	public void testGetDongList() throws Exception{
		String sggCd = "48127";
		MvcResult result = mockMvc.perform(get("/youtaste/search/dong")
											.param("sggCd", sggCd)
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
	
	//맛집 리스트(현재 위치-시군구 기반)
	@Test @Disabled
	public void testGetStoreListBySgg() throws Exception{
		String sggCd = "48170";
		MvcResult result = mockMvc.perform(get("/youtaste/search/store/sgg")
											.param("sggCd", sggCd)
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
	
	//맛집 리스트(시도 기반)
	@Test @Disabled
	public void testGetStoreListBySido() throws Exception{
		String sidoCd = "48";
		MvcResult result = mockMvc.perform(get("/youtaste/search/store/sido")
											.param("sidoCd", sidoCd)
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
	
	//맛집 리스트(동 기반)
	@Test @Disabled
	public void testGetStoreListByDong() throws Exception{
		String dongCd = "4812710400";
		MvcResult result = mockMvc.perform(get("/youtaste/search/store/dong")
											.param("dongCd", dongCd)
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
	
	//맛집 리스트(전국)
	@Test @Disabled
	public void testGetAllStoreList() throws Exception{

		MvcResult result = mockMvc.perform(get("/youtaste/search/store/all")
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
	
	@Test @Disabled
	public void testFingStoreInfo() throws Exception{
		int storeId = 43;
		MvcResult result = mockMvc.perform(get("/youtaste/search/store/detail")
											.param("storeId", storeId+"")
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
