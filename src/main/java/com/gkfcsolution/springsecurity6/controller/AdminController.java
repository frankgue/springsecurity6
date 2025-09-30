package com.gkfcsolution.springsecurity6.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Created on 2025 at 09:32
 * File: null.java
 * Project: springsecurity6
 *
 * @author Frank GUEKENG
 * @date 30/09/2025
 * @time 09:32
 */
@RestController
@RequestMapping("api/v1/admin")
public class AdminController {
    @GetMapping("/home")
    public String home(){
        return "You are on the home page.";
    }
    @GetMapping("/dashboard")
    public String dashboard(){
        return "You are on the dashboard page.";
    }
}
