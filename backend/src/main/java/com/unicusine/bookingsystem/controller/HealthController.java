package com.unicusine.bookingsystem.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/api")
public class HealthController {
    
    @GetMapping("/health")
    public Map <String,String> health(){
        Map<String,String> response = new HashMap<>();
        response.put("status", "ok");
        response.put("message", "Restaurant Booking System is running!");
        return response;
    }

}
