package com.youtaste.domain.dto;

import com.youtaste.domain.entity.ReportEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ReportDTO {

    private Long id;           // 신고 일련번호
    private Long userSn;       // 사용자 일련번호
    private Long bplcSn;       // 사업장 일련번호
    private String title;      // 신고 제목
    private String content;    // 신고 내용
    private Integer catNo;     // 신고 카테고리 번호

    // 👇 나중에 JOIN 데이터 들어오면 채울 값
    private String userName;      // 신고자 이름
    private String userEmail;     // 신고자 이메일
    private String storeAddress;  // 가게 주소

    public static ReportDTO fromEntity(ReportEntity entity) {
        return ReportDTO.builder()
                .id(entity.getDclrSn())
                .userSn(entity.getUserSn())
                .bplcSn(entity.getBplcSn())
                .title(entity.getDclrTtl())
                .content(entity.getDclrCn())
                .catNo(entity.getDclrCatNo())

                // JOIN 미구현 → PLACEHOLDER
                .userName("신고자명(미구현)")
                .userEmail("email@temp.com")
                .storeAddress("가게주소(미구현)")

                .build();
    }
}
