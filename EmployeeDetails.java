
package com.example.demo.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/employee")
public class EmployeeDetails {

    @GetMapping("/{id}")
    public String EmployeeID(
            @PathVariable int id,
            @RequestParam String department) {

        return "Employee ID: " + id +
               " Department: " + department;
    }
}
