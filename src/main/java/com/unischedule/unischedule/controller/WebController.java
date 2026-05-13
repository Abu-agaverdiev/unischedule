package com.unischedule.unischedule.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {

    @GetMapping("/")
    public String home() {
        return "dashboard";  // ← вместо index
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        return "dashboard";
    }
}