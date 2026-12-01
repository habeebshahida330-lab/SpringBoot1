package com.example.demo.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;

@RestController
@RequestMapping("/Student")
public class Name {
    @PostMapping("/name/{newname}")
    public String calling(@PathVariable String newname){
        return newname;
    }
    @PostMapping("/leapyear/{year}")
    public int leapyear(@PathVariable int year){
        return year;
    }
}
