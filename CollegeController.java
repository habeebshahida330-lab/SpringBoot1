package com.example.demo.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/college")
public class CollegeController {

    @GetMapping
    public String college() {
        return "Mother Teresa Institute of Engineering And Technology";
    }

    @GetMapping("/department")
    public String department() {
        return "CSE - DATA SCIENCE";
    }

    @GetMapping("/course")
    public String course() {
        return "Java Full Stack Development";
    }
}