package com.youtaste.domain.dto;

import com.youtaste.domain.entity.StoreCategoryEntity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StoreCategoryDTO {
	private int catno; //카테고리 번호
	private String catName; //카테고리
	
    public static StoreCategoryDTO fromEntity(StoreCategoryEntity entity) {
        return StoreCategoryDTO.builder()
                .catno(entity.getStoreCatNo()) //카테고리 넘버
                .catName(entity.getStoreCatName()) //카테고리

                .build();
    }
    
    
	
}
