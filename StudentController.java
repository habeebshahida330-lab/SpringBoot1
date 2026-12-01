package com.example.demo.Controller;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;

@RestController 
@RequestMapping("/student")
public class StudentController {

    @GetMapping("/studentDetails")
    public String StudentDetails(){
        return "Student ID: 101, Name: Shahida, Department: CSE Data Science";
    }

    @GetMapping("/name")
        public String name(){
            return "Syed Shahida";
    }

    @GetMapping("/department")
    public String department(){
        return "CSE - DATA SCIENCE";
    }
    
}
