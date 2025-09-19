package com.example.aws_spring;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
public class AppController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello AWS!!!";
    }
    
    
}
