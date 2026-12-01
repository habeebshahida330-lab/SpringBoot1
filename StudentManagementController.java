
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
@RequestMapping("/students")
public class StudentManagementController {

    @GetMapping
    public String getAllStudents() {
        return "Displaying all students";
    }

    @GetMapping("/{id}")
    public String getStudentById(@PathVariable int id) {
        return "Student ID: " + id;
    }

    @PostMapping
    public String addStudent(@RequestBody Student student) {
        return "Student added successfully: " + student.getName();
    }

    @PutMapping("/{id}")
    public String updateStudent(
            @PathVariable int id,
            @RequestBody Student student) {

        return "Student updated successfully. ID: " + id
                + ", Name: " + student.getName();
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        return "Student deleted successfully. ID: " + id;
    }
}
