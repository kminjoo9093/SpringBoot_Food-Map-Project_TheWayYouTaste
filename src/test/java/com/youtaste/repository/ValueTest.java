package com.youtaste.repository;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@SpringBootTest
class ValueTest {
    @Value("${filesystem.path.store}")
    private String filesystemPath;

    @Test
    void test() {
        System.out.println("filesystemPath = " + filesystemPath);
    }
}
