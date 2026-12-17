package com.aryan.studentmanagement.controller;

import com.aryan.studentmanagement.model.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    // In-memory list to store students (no database for this exercise)
    private final List<Student> students = new ArrayList<>(List.of(
            new Student(1, "Aryan Singh", "CSE", "aryan@example.com", 88.5),
            new Student(2, "Priya Sharma", "CSE", "priya@example.com", 92.0),
            new Student(3, "Rahul Verma", "ECE", "rahul@example.com", 76.5)
    ));

    // GET /students - Get all students
    @GetMapping
    public List<Student> getAllStudents() {
        return students;
    }

    // GET /students/{id} - Get a student by ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable int id) {
        for (Student student : students) {
            if (student.getStudentId() == id) {
                return ResponseEntity.ok(student);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    // POST /students - Add a new student
    @PostMapping
    public ResponseEntity<Student> addStudent(@RequestBody Student student) {
        students.add(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(student);
    }

    // PUT /students/{id} - Update an existing student
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable int id, @RequestBody Student updatedStudent) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getStudentId() == id) {
                updatedStudent.setStudentId(id);
                students.set(i, updatedStudent);
                return ResponseEntity.ok(updatedStudent);
            }
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    // DELETE /students/{id} - Delete a student by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable int id) {
        boolean removed = students.removeIf(student -> student.getStudentId() == id);
        if (removed) {
            return ResponseEntity.ok("Student with ID " + id + " deleted successfully.");
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student with ID " + id + " not found.");
    }
}
