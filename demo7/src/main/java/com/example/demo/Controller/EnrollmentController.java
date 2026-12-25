package com.example.demo.Controller;

import com.example.demo.Model.Enrollment;
import com.example.demo.Service.EnrollmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/enrollment")
public class EnrollmentController {


        private final EnrollmentService service;

        // Get all enrollments
        @GetMapping("/get")
        public ResponseEntity<?> getAllEnrollments() {

            return ResponseEntity.status(200).body(service.getAllEnrollments());
        }

        // Add enrollment
        @PostMapping("/add")
        public ResponseEntity<?> addEnrollment(@RequestBody @Valid Enrollment enrollment, Errors errors) {

            if (errors.hasErrors()) {
                String message = errors.getFieldError().getDefaultMessage();
                return ResponseEntity.status(400).body(message);
            }

            boolean isAdded = service.addEnrollment(enrollment);

            if (!isAdded) {
                return ResponseEntity.status(400).body("Enrollment ID already exists");
            }

            return ResponseEntity.status(200).body("Enrollment added successfully");
        }

        // Update enrollment
        @PutMapping("/update/{ID}")
        public ResponseEntity<?> updateEnrollment(@PathVariable String ID, @RequestBody @Valid Enrollment enrollment, Errors errors) {

            if (errors.hasErrors()) {
                String message = errors.getFieldError().getDefaultMessage();
                return ResponseEntity.status(400).body(message);
            }

            if (!ID.equals(enrollment.getID())) {
                return ResponseEntity.status(400).body("Enrollment ID cannot be changed");
            }

            boolean isUpdated = service.updateEnrollment(ID, enrollment);

            if (!isUpdated) {
                return ResponseEntity.status(400).body("Enrollment not found");
            }

            return ResponseEntity.status(200).body("Enrollment updated successfully");
        }

        // Delete enrollment
        @DeleteMapping("/delete/{ID}")
        public ResponseEntity<?> deleteEnrollment(@PathVariable String ID) {

            boolean isDeleted = service.deleteEnrollment(ID);

            if (!isDeleted) {
                return ResponseEntity.status(400).body("Enrollment not found");
            }

            return ResponseEntity.status(200).body("Enrollment deleted successfully");
        }

        // Logic 1: Get enrollments by student ID
        @GetMapping("/student/{studentID}")
        public ResponseEntity<?> getEnrollmentsByStudent(@PathVariable String studentID) {

            return ResponseEntity.status(200).body(service.getEnrollmentsByStudent(studentID));
        }

        // Logic 2: Get passed enrollments
        @GetMapping("/passed")
        public ResponseEntity<?> getPassedEnrollments() {

            return ResponseEntity.status(200).body(service.getPassedEnrollments());
        }
    }
