package com.ex02.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class CustomerController {
    @GetMapping("/customers")
    public String getAllCustomers() {
        return "List of customers";
    }

    @PostMapping("/auth/login")
    public String login() {
        return "Login success";
    }

    @PostMapping("/auth/register")
    public String register() {
        return "Register success";
    }
}
