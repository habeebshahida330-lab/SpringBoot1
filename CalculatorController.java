package com.example.demo.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/calculator")
public class CalculatorController {

    @GetMapping("/add")
    public String add(
            @RequestParam int a,@RequestParam int b) {

        int sum = a + b;

        return "Sum: " + sum;
    }

    @GetMapping("/multiply")
    public String multiply(
            @RequestParam int a,@RequestParam int b) {

        int product = a * b;

        return "Product: " + product;
    }
}
