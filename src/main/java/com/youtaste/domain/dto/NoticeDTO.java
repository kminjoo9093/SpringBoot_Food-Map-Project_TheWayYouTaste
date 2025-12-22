package com.youtaste.domain.dto;

import com.youtaste.domain.entity.NoticeEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class NoticeDTO {

    private Integer notiSn;       // 공지 일련번호
    private Integer userSn;       // 사용자 일련번호
    private String title;      // 공지 제목
    private String content;    // 공지 내용
    private LocalDateTime prcsRegYmd;   // 처리 등록일
    private String prcsYn;     // 처리 여부 (Y/N)
    private Integer dclrCatNo; // 신고 카테고리 번호 (Optional)

    // 👇 나중에 JOIN 데이터 들어오면 채울 값
    private String userName;   // 작성자 이름
    private String userEmail;  // 작성자 이메일

    public static NoticeDTO fromEntity(NoticeEntity entity) {
        return NoticeDTO.builder()
                .notiSn(entity.getNotiSn())
                .userSn(entity.getUserSn())
                .title(entity.getNotiTtl())
                .content(entity.getNotiCn())
                .prcsRegYmd(entity.getPrcsRegYmd())
                .prcsYn(entity.getPrcsYn())
                .dclrCatNo(entity.getDclrCatNo())

                // JOIN 미구현 → PLACEHOLDER
                .userName("작성자명(미구현)")
                .userEmail("email@temp.com")

                .build();
    }
}
