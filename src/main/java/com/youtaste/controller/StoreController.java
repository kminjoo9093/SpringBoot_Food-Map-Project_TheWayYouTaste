package com.youtaste.controller;

import java.io.File;
import java.time.LocalDate;
import java.util.Map;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.youtaste.domain.dto.NormalizedAddressDTO;
import com.youtaste.domain.entity.HistoryEntity;
import com.youtaste.domain.entity.StoreEntity;
import com.youtaste.method.AddressNormalizer;
import com.youtaste.service.HistoryService;
import com.youtaste.service.StoreService;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

@RestController
@RequiredArgsConstructor
@RequestMapping("/youtaste/store")
@Log4j2
public class StoreController {

	private final HistoryService historyService;
	private final StoreService storeService;
	
	private final String STORE_UPLOAD_DIR = "C:/upload/store/";
    private final String CERT_UPLOAD_DIR = "C:/upload/cert/";
    	
    @GetMapping("/check-brno")
    public ResponseEntity<?> checkBrNo(@RequestParam("brno") String brno) {
        Optional<StoreEntity> existing = storeService.findByBrno(brno);

        if (existing.isPresent()) {
            return ResponseEntity.ok(Map.of(
                "exists", true,
                "userReg", existing.get().getUserReg(),
                "bzmnReg", existing.get().getBzmnReg()
            ));
        }
        log.info("Received brNo: {}", brno);

        return ResponseEntity.ok(Map.of("exists", false));
    }

	
    @PostMapping("/register")
    public ResponseEntity<?> registerStore(
            @RequestParam("userSn") int userSn,
            @RequestParam("brno") String brno,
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
            @RequestParam("registerType") String registerType, // "USER" or "BUSINESS"
            @RequestPart(value = "storeImage", required = false) MultipartFile storeImage,
            @RequestPart(value = "VerifyImage", required = false) MultipartFile verifyImage
    ) throws Exception {

        Optional<StoreEntity> existingOpt = storeService.findByBrno(brno.trim());
        StoreEntity existing = existingOpt.orElse(null);

        // 중복 처리 로직
        if ("USER".equals(registerType)) {
            if (existing != null) {
                if (existing.getUserReg() == 1) {
                    return ResponseEntity
                            .status(409)
                            .body(Map.of("message", "이미 사용자 등록된 사업자번호입니다."));
                }
                if (existing.getBzmnReg() == 1 && existing.getUserReg() == 0) {
                    // BUSINESS만 등록되어 있으면 USER 등록 가능
                    existing.setUserReg(1);
                    storeService.save(existing);
                    return ResponseEntity.ok(Map.of("message", "이미 등록된 사업자번호에 USER 등록 완료."));
                }
            }
            // DB에 존재하지 않으면 새 USER 등록
            userReg = 1;
            bzmnReg = 0;
        } else if ("BUSINESS".equals(registerType)) {
            if (existing != null) {
                if (existing.getBzmnReg() == 1) {
                    return ResponseEntity
                            .status(409)
                            .body(Map.of("message", "이미 사업자 등록된 사업자번호입니다."));
                }
                if (existing.getUserReg() == 1 && existing.getBzmnReg() == 0) {
                    // 기존 USER -> update 후 BUSINESS 등록
                    existing.setBzmnReg(1);
                    existing.setRprsvNm(owner);
                    existing.setBplcNm(storeName);
                    existing.setBgngTm(openTime.replace(":", ""));
                    existing.setDdlnTm(closeTime.replace(":", ""));
                    storeService.save(existing);
                    return ResponseEntity.ok(Map.of("message", "USER 정보에 BUSINESS 등록 업데이트 완료."));
                }
            }
            // DB에 존재하지 않으면 새 BUSINESS 등록
            userReg = 0;
            bzmnReg = 1;
        }

        // 파일 저장
        String storeImgPath = null;
        String storeImgUrl = null;
        String certImgPath = null;
        String certImgUrl = null;

        if (storeImage != null && !storeImage.isEmpty()) {
            new File(STORE_UPLOAD_DIR).mkdirs();
            String fileName = System.currentTimeMillis() + "_" + storeImage.getOriginalFilename();
            storeImgPath = STORE_UPLOAD_DIR + fileName;
            storeImage.transferTo(new File(storeImgPath));
            storeImgUrl = "/uploads/store/" + fileName;
        }

        if (verifyImage != null && !verifyImage.isEmpty()) {
            new File(CERT_UPLOAD_DIR).mkdirs();
            String fileName = System.currentTimeMillis() + "_" + verifyImage.getOriginalFilename();
            certImgPath = CERT_UPLOAD_DIR + fileName;
            verifyImage.transferTo(new File(certImgPath));
            certImgUrl = "/uploads/cert/" + fileName;
        }

        // 주소 정규화
        NormalizedAddressDTO addr = AddressNormalizer.normalize(sido, sigungu, bname, bcode);

        // HistoryEntity 생성
        HistoryEntity history = HistoryEntity.builder()
                .userSn(userSn)
                .brno(brno)
                .rprsvNm(owner != null ? owner : "손님등록")
                .roadNmAddr(roadAddress)
                .daddr(detailAddress)
                .bplcNm(storeName)
                .bgngTm(openTime.replace(":", ""))
                .ddlnTm(closeTime.replace(":", ""))
                .storeCatNo(category)
                .userReg(userReg)
                .bzmnReg(bzmnReg)
                .prcsRegYmd(LocalDate.now())
                .stdgCd(bcode)                   // 4817010900 (프론트에서 온 전체 코드)
                .stdgCtpvCd(addr.getSidoCode())  // 48
                .sttyEmdNm(addr.getDong())       // "대안동" 또는 "합성동"
                .ctpvNm(addr.getCity())          // "경남" (AddressNormalizer에서 잘라준 값)
                .sggCd(addr.getSggCd())          // 48170 (AddressNormalizer에서 만든 5자리 코드)
                .sggNm(addr.getDistrict())
                .amtySrvc(convenience)
                .bplcPhoto(storeImgPath)
                .certPhoto(certImgPath)
                .build();

        // DB 저장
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
