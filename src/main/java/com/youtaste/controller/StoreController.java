package com.youtaste.controller;

import java.io.File;
import java.time.LocalDate;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.youtaste.domain.dto.NormalizedAddressDTO;
import com.youtaste.domain.entity.HistoryEntity;
import com.youtaste.method.AddressNormalizer;
import com.youtaste.service.HistoryService;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@RestController
@RequiredArgsConstructor
@RequestMapping("/youtaste/store")
@Log4j2
public class StoreController {

	private final HistoryService historyService;
	
	private final String STORE_UPLOAD_DIR = "C:/upload/store/";
    private final String CERT_UPLOAD_DIR = "C:/upload/cert/";
	
	 @PostMapping("/register")
	    public ResponseEntity<?> registerStore(
	    		@RequestParam("userSn") int userSn,

	    	    @RequestParam("brNo") String brNo,
	    	    @RequestParam(value = "owner", required = false) String owner,
	    	    @RequestParam("storeName") String storeName,

	    	    @RequestParam("roadAddress") String roadAddress,
	    	    @RequestParam("detailAddress") String detailAddress,
	    	    @RequestParam("sido") String sido,
	    	    @RequestParam("sigungu") String sigungu,
	    	    @RequestParam("bname") String bname,
	    	    @RequestParam("sidoCode") String sidoCode,
	    	    @RequestParam("siGunGuCode") String siGunGuCode,
	    	    @RequestParam("bcode") String bcode,
	    	    @RequestParam("userReg") int userReg,
	    	    @RequestParam("bzmnReg") int bzmnReg,
	    	    @RequestParam("openTime") String openTime,
	    	    @RequestParam("closeTime") String closeTime,
	    	    @RequestParam("category") int category,

	    	    @RequestParam("convenience") String convenience,
	    	    @RequestParam("menuList") String menuList,

	    	    @RequestPart(value = "storeImage", required = false) MultipartFile storeImage,
	    	    @RequestPart(value = "VerifyImage", required = false) MultipartFile verifyImage
	    ) throws Exception {

	        log.info("가게 등록 요청");

	        /* ======================
	           파일 저장 (예시)
	        ====================== */
	        String storeImgPath = null;
	        String storeImgUrl = null;

	        String certImgPath = null;
	        String certImgUrl = null;
	        
	     // 1️가게 대표 이미지
	        if (storeImage != null && !storeImage.isEmpty()) {
	            new File(STORE_UPLOAD_DIR).mkdirs();
	            String fileName = System.currentTimeMillis() + "_" + storeImage.getOriginalFilename();
	            storeImgPath = STORE_UPLOAD_DIR + fileName;
	            storeImage.transferTo(new File(storeImgPath));
	            storeImgUrl = "/uploads/store/" + fileName; // WebConfig에서 매핑 필요
	        }

	        // 2️ 인증 이미지
	        if (verifyImage != null && !verifyImage.isEmpty()) {
	            new File(CERT_UPLOAD_DIR).mkdirs();
	            String fileName = System.currentTimeMillis() + "_" + verifyImage.getOriginalFilename();
	            certImgPath = CERT_UPLOAD_DIR + fileName;
	            verifyImage.transferTo(new File(certImgPath));
	            certImgUrl = "/uploads/cert/" + fileName;
	        }

	        /* ======================
	           HistoryEntity 생성
	        ====================== */
	        NormalizedAddressDTO addr = AddressNormalizer.normalize(
	                sido,
	                sigungu,
	                bname,
	                bcode
	        );
	        HistoryEntity history = HistoryEntity.builder()
	                .userSn(userSn) // TODO: 로그인 사용자로 교체
	                .brno(brNo)
	                .rprsvNm(owner != null? owner : "손님등록")
	                .roadNmAddr(roadAddress)
	                .daddr(detailAddress)
	                .bplcNm(storeName)
	                .bgngTm(openTime.replace(":", "")) // 0900
	                .ddlnTm(closeTime.replace(":", "")) // 2200
	                .storeCatNo(category)
	                .userReg(userReg)
	                .bzmnReg(owner != null ? 1 : 0)
	                .prcsRegYmd(LocalDate.now())
	                .stdgCd(addr.getBcode())
	                .stdgCtpvCd(addr.getSidoCode())//
	                .sttyEmdNm(addr.getDong())//
	                .ctpvNm(addr.getCity())//
	                .sggCd(siGunGuCode)//
	                .sggNm(addr.getDistrict())//
	                .amtySrvc(convenience)
	                .bplcPhoto(storeImgPath)
	                .certPhoto(certImgPath)
	                .build();

	        HistoryEntity saved = historyService.save(history);

	        return ResponseEntity.ok(Map.of(
	                "history", saved,
	                "storeImageUrl", storeImgUrl,
	                "verifyImageUrl", certImgUrl
	        ));
	    }
	 
	 @PostMapping("/upload-images")
	 public ResponseEntity<?> uploadStoreImages(
	         @RequestParam("storeImage") MultipartFile storeImage,
	         @RequestParam("verifyImage") MultipartFile verifyImage
	 ) throws Exception {

	     String storeImgPath = null;
	     String certImgPath = null;

	     if (storeImage != null && !storeImage.isEmpty()) {
	         String path = "C:/upload/store/";
	         new File(path).mkdirs();
	         storeImgPath = path + System.currentTimeMillis() + "_" + storeImage.getOriginalFilename();
	         storeImage.transferTo(new File(storeImgPath));
	     }

	     if (verifyImage != null && !verifyImage.isEmpty()) {
	         String path = "C:/upload/cert/";
	         new File(path).mkdirs();
	         certImgPath = path + System.currentTimeMillis() + "_" + verifyImage.getOriginalFilename();
	         verifyImage.transferTo(new File(certImgPath));
	     }

	     return ResponseEntity.ok(Map.of(
	             "storeImagePath", storeImgPath,
	             "certImagePath", certImgPath
	     ));
	 }
	
	
	
	
}
