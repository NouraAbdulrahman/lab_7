package com.example.demo.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Enrollment {

        @NotBlank(message = "ID cannot be empty")
        private String ID;

        @NotEmpty(message = "Student ID cannot be empty")
        private String studentID;

        @NotBlank(message = "Course ID cannot be empty")
        private String courseID;

        @NotBlank(message = "Status cannot be empty")
        @Pattern(regexp = "Active|Completed|Dropped", message = "Status must be Active, Completed, or Dropped")
        private String status;

        @NotNull(message = "Grade cannot be empty")
        @DecimalMin(value = "0.0", message = "Grade cannot be negative")
        @DecimalMax(value = "100.0", message = "Grade cannot exceed 100")
        private Double grade;
    }
