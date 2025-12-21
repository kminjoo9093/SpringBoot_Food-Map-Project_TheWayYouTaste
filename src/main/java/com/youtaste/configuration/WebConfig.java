package com.youtaste.configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer{

	@Override
	public void addCorsMappings(CorsRegistry registry) {
			registry.addMapping("/**")
					.allowedOrigins("http://localhost:3000","http://192.168.0.11:3000")
					.allowedMethods("GET","POST","PUT","PATCH","DELETE","OPTIONS")
					.allowedHeaders("*")
					.allowCredentials(true)
					.maxAge(3600) //1시간 동안 응답한 것에 대한 캐시를 유지하라는 뜻
					;
	}
	
	@Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 브라우저 주소창의 /uploads/** 패턴을 D:/upload/ 폴더와 연결
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:///D:/upload/"); // ★ C: 에서 D: 로 변경
    }
}
