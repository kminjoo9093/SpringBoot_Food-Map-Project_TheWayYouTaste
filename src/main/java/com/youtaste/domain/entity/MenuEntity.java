//package com.youtaste.domain.entity;
//
//import jakarta.persistence.Column;
//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.persistence.SequenceGenerator;
//import jakarta.persistence.Table;
//import lombok.AllArgsConstructor;
//import lombok.Builder;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//import lombok.ToString;
//
//@Entity
//@Table(name = "MENU")
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//@ToString
//
//public class MenuEntity {
//	@Id
//    @GeneratedValue(
//            strategy = GenerationType.SEQUENCE,
//            generator = "menu_seq_generator"
//    )
//    @Column(name = "MENU_SN", nullable = false, columnDefinition = "NUMBER(22)")
//	private int menuSn; //메뉴 번호
//	
//	@Column(name = "BPLC_SN", nullable = false, columnDefinition = "NUMBER(5)")
//	private int bplcSn; //매장번호	
//	
//	@Column(name = "MENU_NM", nullable = false, columnDefinition = "VARCHAR2(100)")
//	private String menuNm; //메뉴
//	
//	@Column(name = "MENU_PRC", nullable = false, columnDefinition = "NUMBER(7)")
//	private int menuPrc; //가격
//}