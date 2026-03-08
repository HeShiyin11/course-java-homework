package com.example.hellosample.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/hello")
    public String sayHello() {
        return "Hello Git & SpringBoot!";
    }

    @GetMapping("/health")
    public String healthCheck() {
        return "服务运行正常";
    }
}