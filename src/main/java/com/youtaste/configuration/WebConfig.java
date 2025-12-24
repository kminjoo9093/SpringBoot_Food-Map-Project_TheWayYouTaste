package com.youtaste.configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer{
	
	@Value("${filesystem.path.store}")
    private String filesystemPathStore;
	
	@Value("${filesystem.path.cert}")
    private String filesystemPathCert;
	
	@Value("${filesystem.path.review}")
    private String filesystemPathReview;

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

        // 가게 이미지
        registry.addResourceHandler("/uploads/store/**")
                .addResourceLocations(filesystemPathStore);

        // 인증 이미지
        registry.addResourceHandler("/uploads/cert/**")
                .addResourceLocations(filesystemPathCert);
        
        // 리뷰 이미지
        registry.addResourceHandler("/uploads/review/**")
        		.addResourceLocations(filesystemPathReview);
    }
    
    
}
