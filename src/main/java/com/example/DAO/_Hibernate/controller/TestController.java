package com.example.DAO._Hibernate.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/")
    public String home() {
        return "Spring Boot Application is running! H2 Console should be at: <a href='/h2-console'>/h2-console</a>";
    }

    @GetMapping("/test")
    public String test() {
        return "Test endpoint works!";
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}