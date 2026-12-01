package com.example.demo.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController 
@RequestMapping("/Student")
public class StudentId {
    @GetMapping("/{id}")
    public String StudentID(
            @PathVariable int id) {

        return "Student ID: " + id ;
               
    }
}
