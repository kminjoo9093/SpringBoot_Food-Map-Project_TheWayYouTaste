package com.youtaste.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.youtaste.service.ReviewLikeService;

@RestController
@RequestMapping("/api/review/{evlSn}/likes") // 여기서 이미 기초 경로를 잡았습니다.
public class ReviewLikeController {

    private final ReviewLikeService reviewLikeService;

    @Autowired
    public ReviewLikeController(ReviewLikeService reviewLikeService) {
        this.reviewLikeService = reviewLikeService;
    }

    // 좋아요 토글 (추가/취소)
    // 수정 후 경로: /api/review/{evlSn}/likes/{userSn}/toggle
    @PostMapping("/{userSn}/toggle") // 앞부분 중복 제거!
    public ResponseEntity<?> toggleLike(
        @PathVariable("evlSn") int evlSn, 
        @PathVariable("userSn") int userSn
    ) {
        reviewLikeService.toggleLike(evlSn, userSn);
        return ResponseEntity.ok("좋아요 상태가 변경되었습니다.");
    }

 // 좋아요 개수 조회
    @GetMapping("/count")
    public ResponseEntity<Integer> getLikeCount(@PathVariable("evlSn") int evlSn) {
        int count = (int) reviewLikeService.getLikeCount(evlSn);
        return ResponseEntity.ok(count);
    }
    
 // 리뷰에 좋아요를 눌렀는지 확인
    @GetMapping("/{userSn}/status")
    public ResponseEntity<Boolean> getLikeStatus(
        @PathVariable("evlSn") int evlSn,
        @PathVariable("userSn") int userSn
    ) {
        boolean isLiked = reviewLikeService.isLiked(evlSn, userSn);
        return ResponseEntity.ok(isLiked);
    }
}