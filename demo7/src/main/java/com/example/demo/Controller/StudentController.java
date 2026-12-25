package com.example.demo.Controller;


import com.example.demo.Model.Student;
import com.example.demo.Service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/student")
public class StudentController {

        private final StudentService service;

        // Get all students
        @GetMapping("/get")
        public ResponseEntity<?>getAllStudents() {
            return ResponseEntity.status(200).body(service.getAllStudents());
        }

        // Add student
        @PostMapping("/add")
        public ResponseEntity<?> addStudent(@RequestBody @Valid Student student, Errors errors) {

            if (errors.hasErrors()) {
                String message = errors.getFieldError().getDefaultMessage();
                return ResponseEntity.status(400).body(message);
            }

            boolean isAdded = service.addStudent(student);

            if (!isAdded) {
                return ResponseEntity.status(400).body("Student ID already exists");
            }

            return ResponseEntity.status(200).body("Student added successfully");
        }

        // Update student
        @PutMapping("/update/{ID}")
        public ResponseEntity<?> updateStudent(@PathVariable String ID, @RequestBody @Valid Student student, Errors errors) {

            if (errors.hasErrors()) {
                String message = errors.getFieldError().getDefaultMessage();
                return ResponseEntity.status(400).body(message);
            }

            if (!ID.equals(student.getID())) {
                return ResponseEntity.status(400).body("Student ID cannot be changed");
            }

            boolean isUpdated = service.updateStudent(ID, student);

            if (!isUpdated) {
                return ResponseEntity.status(400).body("Student not found");
            }

            return ResponseEntity.status(200).body("Student updated successfully");
        }

        // Delete student
        @DeleteMapping("/delete/{ID}")
        public ResponseEntity<?> deleteStudent(@PathVariable String ID) {

            boolean isDeleted = service.deleteStudent(ID);

            if (!isDeleted) {
                return ResponseEntity.status(400).body("Student not found");
            }

            return ResponseEntity.status(200).body("Student deleted successfully");
        }

        // Logic 1: Get excellent students
        @GetMapping("/excellent")
        public ResponseEntity<?> getExcellentStudents() {

            return ResponseEntity.status(200).body(service.getExcellentStudents());
        }

        // Logic 2: Get students by major
        @GetMapping("/major/{major}")
        public ResponseEntity<?> getStudentsByMajor(@PathVariable String major) {

            return ResponseEntity.status(200).body(service.getStudentsByMajor(major));
        }
    }


