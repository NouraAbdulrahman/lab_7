package com.example.demo.Controller;


import com.example.demo.Model.Course;
import com.example.demo.Service.CourseServise;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/course")
public class CourseController {

        private final CourseServise service;

        // Get all courses
        @GetMapping("/get")
        public ResponseEntity<?> getAllCourses() {

            return ResponseEntity.status(200).body(service.getAllCourses());
        }

        // Add course
        @PostMapping("/add")
        public ResponseEntity<?> addCourse(@RequestBody @Valid Course course, Errors errors) {

            if (errors.hasErrors()) {
                String message = errors.getFieldError().getDefaultMessage();
                return ResponseEntity.status(400).body(message);
            }

            boolean isAdded = service.addCourse(course);

            if (!isAdded) {
                return ResponseEntity.status(400).body("Course ID already exists");
            }

            return ResponseEntity.status(200).body("Course added successfully");
        }

        // Update course
        @PutMapping("/update/{ID}")
        public ResponseEntity<?> updateCourse(@PathVariable String ID, @RequestBody @Valid Course course, Errors errors) {

            if (errors.hasErrors()) {
                String message = errors.getFieldError().getDefaultMessage();
                return ResponseEntity.status(400).body(message);
            }

            if (!ID.equals(course.getID())) {
                return ResponseEntity.status(400).body("Course ID cannot be changed");
            }

            boolean isUpdated = service.updateCourse(ID, course);

            if (!isUpdated) {
                return ResponseEntity.status(400).body("Course not found");
            }

            return ResponseEntity.status(200).body("Course updated successfully");
        }

        // Delete course
        @DeleteMapping("/delete/{ID}")
        public ResponseEntity<?> deleteCourse(@PathVariable String ID) {

            boolean isDeleted = service.deleteCourse(ID);

            if (!isDeleted) {
                return ResponseEntity.status(400).body("Course not found");
            }

            return ResponseEntity.status(200).body("Course deleted successfully");
        }

        // Logic 1: Get available courses
        @GetMapping("/available")
        public ResponseEntity<?> getAvailableCourses() {

            return ResponseEntity.status(200).body(service.getAvailableCourses());
        }

        // Logic 2: Get courses by hours
        @GetMapping("/hours/{hours}")
        public ResponseEntity<?> getCoursesByHours(@PathVariable int hours) {

            return ResponseEntity.status(200).body(service.getCoursesByHours(hours));
        }
    }

