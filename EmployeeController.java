
package com.example.demo.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @GetMapping
    public String getAllEmployees() {
        return "Displaying all employees";
    }

    @GetMapping("/{id}")
    public String getEmployeeById(@PathVariable int id) {
        return "Employee ID: " + id;
    }

    @PostMapping
    public String addEmployee(@RequestBody Employee employee) {
        return "Employee added successfully: "
                + employee.getEmployeeName();
    }

    @PutMapping("/{id}")
    public String updateSalary(
            @PathVariable int id,
            @RequestBody Employee employee) {

        return "Employee salary updated successfully. ID: " + id
                + ", New Salary: " + employee.getSalary();
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id) {
        return "Employee deleted successfully. ID: " + id;
    }
}
