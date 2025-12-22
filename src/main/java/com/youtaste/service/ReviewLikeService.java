package com.youtaste.service;

public interface ReviewLikeService {

    // 리뷰 좋아요 토글 (추가 또는 취소)
    void toggleLike(int evlSn, int userSn);

    // 특정 리뷰의 좋아요 수 가져오기
    long getLikeCount(int evlSn);

	boolean isLiked(int evlSn, int userSn);

}
