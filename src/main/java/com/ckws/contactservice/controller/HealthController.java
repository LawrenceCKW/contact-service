package com.ckws.contactservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/api/contact/health")
    public String health() {
        return "Contact service is up";
    }
}