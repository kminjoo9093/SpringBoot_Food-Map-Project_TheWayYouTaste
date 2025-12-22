package com.youtaste.controller;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.youtaste.domain.dto.ReviewDTO;
import com.youtaste.service.ReviewService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class ReviewController {

    private final ReviewService reviewService;
    private final ObjectMapper objectMapper;

    private static final String UPLOAD_DIR = "D:/upload/review/";

    // 리뷰 등록
    @PostMapping("/review")
    public ResponseEntity<Integer> registerReview(
            @RequestPart("review") String reviewJson,
            @RequestPart(value = "images", required = false) List<MultipartFile> images
    ) throws Exception {

        ReviewDTO dto = objectMapper.readValue(reviewJson, ReviewDTO.class);

        if (dto.getUserSn() == 0 || dto.getBplcSn() == 0) {
            return ResponseEntity.badRequest().build();
        }

        File uploadDir = new File(UPLOAD_DIR);
        if (!uploadDir.exists()) uploadDir.mkdirs();

        List<String> savedPaths = new ArrayList<>();
        if (images != null) {
            for (MultipartFile file : images) {
                if (file.isEmpty()) continue;

                String originalFilename = file.getOriginalFilename();
                String extension = "";
                String fileNameWithoutExt = originalFilename;

                // 확장자 분리 처리
                int lastDotIndex = originalFilename.lastIndexOf(".");
                if (lastDotIndex > 0) {
                    extension = originalFilename.substring(lastDotIndex);
                    fileNameWithoutExt = originalFilename.substring(0, lastDotIndex);
                }

                // 파일명 정제: 공백 및 특수문자를 언더바(_)로 치환
                String cleanFileName = fileNameWithoutExt.replaceAll("[^a-zA-Z0-9가-힣]", "_");
                
                // 날짜시간 포맷 (밀리초까지 추가하면 중복 방지에 더 유리합니다)
                String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmssSSS"));

                // 최종 파일명 생성
                String newFilename = cleanFileName + "_" + timestamp + extension;

                File saveFile = new File(UPLOAD_DIR + File.separator + newFilename);
                file.transferTo(saveFile);
                savedPaths.add(newFilename);
            }
        }

        dto.setEvlPhoto1(savedPaths.size() > 0 ? savedPaths.get(0) : null);
        dto.setEvlPhoto2(savedPaths.size() > 1 ? savedPaths.get(1) : null);
        dto.setEvlPhoto3(savedPaths.size() > 2 ? savedPaths.get(2) : null);

        int reviewId = reviewService.register(dto);
        return ResponseEntity.ok(reviewId);
    }

    // 리뷰 조회
    @GetMapping("/reviews/{bplcSn}")
    public ResponseEntity<List<ReviewDTO>> getReviewsByStoreId(@PathVariable("bplcSn") int bplcSn) {
        System.out.println(">>> 리액트에서 받은 상점번호: " + bplcSn); 
        
        List<ReviewDTO> reviews = reviewService.getReviewsByStoreId(bplcSn);
        System.out.println(">>> 조회된 리뷰 개수: " + reviews.size());
        
        return ResponseEntity.ok(reviews);
    }
    
    // 리뷰 좋아요
    @PostMapping("/review/like/{evlSn}")
    public ResponseEntity<Integer> handleLike(
            @PathVariable("evlSn") int evlSn, 
            @RequestParam("isPlus") boolean isPlus) {
        
        int updatedCount = reviewService.updateLikeCount(evlSn, isPlus);
        return ResponseEntity.ok(updatedCount);
    }
}