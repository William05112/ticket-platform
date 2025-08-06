package com.example.ticketplatform.ticket_platform.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    
    @GetMapping("/test")
    public String test() {
        return "Test OK - Il server funziona";
    }
    
    @GetMapping("/test-simple")
    public String testSimple() {
        return "Test semplice OK";
    }
}


