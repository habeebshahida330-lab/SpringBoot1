
package com.example.demo.Controller;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentControllerMini {

    // Temporary storage
    private ArrayList<StudentMini> students = new ArrayList<>();

    // GET: Display all students
    @GetMapping
    public ArrayList<StudentMini> getAllStudents() {
        return students;
    }

    // GET: Search student by ID
    @GetMapping("/{id}")
    public Object getStudentById(@PathVariable int id) {

        for (StudentMini student : students) {
            if (student.getStudentId() == id) {
                return student;
            }
        }

        return "Student not found";
    }

    // GET: Search students by department
    @GetMapping("/department")
    public List<StudentMini> getStudentsByDepartment(
            @RequestParam String name) {

        ArrayList<StudentMini> result = new ArrayList<>();

        for (StudentMini student : students) {
            if (student.getDepartment().equalsIgnoreCase(name)) {
                result.add(student);
            }
        }

        return result;
    }

    // GET: Search students by name
    @GetMapping("/search")
    public List<StudentMini> searchStudentByName(
            @RequestParam String name) {

        ArrayList<StudentMini> result = new ArrayList<>();

        for (StudentMini student : students) {
            if (student.getStudentName()
                    .toLowerCase()
                    .contains(name.toLowerCase())) {

                result.add(student);
            }
        }

        return result;
    }

    // GET: Filter students by minimum marks
    @GetMapping("/filter")
    public List<StudentMini> filterStudents(
            @RequestParam double minMarks) {

        ArrayList<StudentMini> result = new ArrayList<>();

        for (StudentMini student : students) {
            if (student.getMarks() >= minMarks) {
                result.add(student);
            }
        }

        return result;
    }

    // POST: Add student
    @PostMapping
    public String addStudent(@RequestBody StudentMini student) {

        // Prevent duplicate student ID
        for (StudentMini s : students) {
            if (s.getStudentId() == student.getStudentId()) {
                return "Student ID already exists";
            }
        }

        students.add(student);

        return "Student added successfully";
    }

    // PUT: Update student
    @PutMapping("/{id}")
    public String updateStudent(@PathVariable int id,
                               @RequestBody StudentMini updatedStudent) {

        for (int i = 0; i < students.size(); i++) {

            StudentMini student = students.get(i);

            if (student.getStudentId() == id) {

                updatedStudent.setStudentId(id);
                students.set(i, updatedStudent);

                return "Student updated successfully";
            }
        }

        return "Student not found";
    }

    // DELETE: Delete student
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).getStudentId() == id) {

                students.remove(i);

                return "Student deleted successfully";
            }
        }

        return "Student not found";
    }

    // Additional: Count students
    @GetMapping("/count")
    public int getStudentCount() {
        return students.size();
    }

    // Additional: Students with marks above 90
    @GetMapping("/above90")
    public List<StudentMini> getStudentsAbove90() {

        ArrayList<StudentMini> result = new ArrayList<>();

        for (StudentMini student : students) {
            if (student.getMarks() > 90) {
                result.add(student);
            }
        }

        return result;
    }

    // Additional: Search by department and gender
    @GetMapping("/department-gender")
    public List<StudentMini> searchByDepartmentAndGender(
            @RequestParam String department,
            @RequestParam String gender) {

        ArrayList<StudentMini> result = new ArrayList<>();

        for (StudentMini student : students) {

            if (student.getDepartment().equalsIgnoreCase(department)
                    && student.getGender().equalsIgnoreCase(gender)) {

                result.add(student);
            }
        }

        return result;
    }

    // Additional: Student with highest marks
    @GetMapping("/topper")
    public Object getTopper() {

        if (students.isEmpty()) {
            return "No students available";
        }

        StudentMini topper = students.get(0);

        for (StudentMini student : students) {
            if (student.getMarks() > topper.getMarks()) {
                topper = student;
            }
        }

        return topper;
    }

    // Additional: Average marks
    @GetMapping("/average")
    public String getAverageMarks() {

        if (students.isEmpty()) {
            return "No students available";
        }

        double total = 0;

        for (StudentMini student : students) {
            total += student.getMarks();
        }

        double average = total / students.size();

        return "Average marks: " + average;
    }
}
