package com.example.SpringSecurityDemo.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "home";  // => templates/home.html
    }

    @GetMapping("/user/dashboard")
    public String userDashboard() {
        return "user-dashboard"; // => templates/user-dashboard.html
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard() {
        return "admin-dashboard"; // => templates/admin-dashboard.html
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login"; // login.html dans templates
    }
}
