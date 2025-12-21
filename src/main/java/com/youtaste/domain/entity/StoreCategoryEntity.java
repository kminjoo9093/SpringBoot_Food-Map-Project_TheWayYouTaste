package com.youtaste.domain.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "STORECATEGORY")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@SequenceGenerator(
        name = "storecategory_seq_generator",
        sequenceName = "STORECATEGORY_SEQ", // 오라클 시퀀스명
        allocationSize = 1
)

public class StoreCategoryEntity {
	@Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "storecategory_seq_generator"
    )
    @Column(name = "STORE_CAT_NO", nullable = false, columnDefinition = "NUMBER(2)")
	private int storeCatNo; //카테고리 번호
	
	@Column(name = "STORE_CAT", nullable = false, columnDefinition = "VARCHAR2(30) ")
	private String storeCatName; //카테고리	

	public String getCatNm() {
		return this.storeCatName;
	}
}
