package com.example.demo.Controller;

import com.example.demo.Model.Instructor;
import com.example.demo.Service.InstructorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/instructor")
public class InstructorController {


        private final InstructorService service;

        // Get all instructors
        @GetMapping("/get")
        public ResponseEntity<?> getAllInstructors() {

            return ResponseEntity.status(200).body(service.getAllInstructors());
        }

        // Add instructor
        @PostMapping("/add")
        public ResponseEntity<?> addInstructor(@RequestBody @Valid Instructor instructor, Errors errors) {

            if (errors.hasErrors()) {
                String message = errors.getFieldError().getDefaultMessage();
                return ResponseEntity.status(400).body(message);
            }

            boolean isAdded = service.addInstructor(instructor);

            if (!isAdded) {
                return ResponseEntity.status(400).body("Instructor ID already exists");
            }

            return ResponseEntity.status(200).body("Instructor added successfully");
        }

        // Update instructor
        @PutMapping("/update/{ID}")
        public ResponseEntity<?> updateInstructor(@PathVariable String ID, @RequestBody @Valid Instructor instructor, Errors errors) {
            if (errors.hasErrors()) {
                String message = errors.getFieldError().getDefaultMessage();
                return ResponseEntity.status(400).body(message);
            }

            if (!ID.equals(instructor.getID())) {
                return ResponseEntity.status(400).body("Instructor ID cannot be changed");
            }

            boolean isUpdated = service.updateInstructor(ID, instructor);

            if (!isUpdated) {
                return ResponseEntity.status(400).body("Instructor not found");
            }

            return ResponseEntity.status(200).body("Instructor updated successfully");
        }

        // Delete instructor
        @DeleteMapping("/delete/{ID}")
        public ResponseEntity<?> deleteInstructor(@PathVariable String ID) {

            boolean isDeleted = service.deleteInstructor(ID);

            if (!isDeleted) {
                return ResponseEntity.status(400).body("Instructor not found");
            }

            return ResponseEntity.status(200).body("Instructor deleted successfully");
        }

        // Logic 1: Get instructors by experience
        @GetMapping("/experience/{years}")
        public ResponseEntity<?> getInstructorsByExperience(@PathVariable int years) {

            return ResponseEntity.status(200).body(service.getInstructorsByExperience(years));
        }

        // Logic 2: Get instructors by specialization
        @GetMapping("/specialization/{specialization}")
        public ResponseEntity getInstructorsBySpecialization(@PathVariable String specialization) {

            return ResponseEntity.status(200).body(service.getInstructorsBySpecialization(specialization));
        }
    }

