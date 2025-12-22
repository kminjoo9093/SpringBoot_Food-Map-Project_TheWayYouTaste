package com.youtaste.controller;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/store")  // /api/store 경로로 요청을 처리
public class StoreController {

    @GetMapping("/register")  // POST 요청을 받는 메서드
    public String registerStore(@RequestParam Map<String, String> formData) {
        System.out.println("Received Form Data:");
        
        formData.forEach((key, value) -> System.out.println(key + ": " + value));

        return "Form data received successfully!";
    }
}

