package com.example.ehc_appeal.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    @GetMapping("/")
    public String showDashboard() {
        return "dashboard";
    }

    @GetMapping("/appeals")
    public String showAppeal() {
        return "appeals";
    }

    @GetMapping("/register-appeal")
    public String showRegisterAppeal() {
        return "register-appeal";
    }
}
