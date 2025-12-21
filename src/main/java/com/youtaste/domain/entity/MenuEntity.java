package com.youtaste.domain.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "MENU")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@SequenceGenerator(
        name = "menu_seq_generator",       // JPA에서 사용할 이름
        sequenceName = "Menu_SEQ",         // 오라클에 존재하는 시퀀스
        allocationSize = 1
)
public class MenuEntity {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "menu_seq_generator"
    )
    @Column(name = "MENU_SN", nullable = false)
    private int menuSn; // 메뉴 일련번호

    @Column(name = "BPLC_SN", nullable = false)
    private int bplcSn; // 사업장 일련번호

    @Column(name = "MENU_NM", nullable = false)
    private String menuNm; // 메뉴 명

    @Column(name = "MENU_PRC", nullable = false, length = 100)
    private int menuPrc; // 신고 제목


}
