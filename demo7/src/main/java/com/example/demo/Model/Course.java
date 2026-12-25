package com.example.demo.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Course {

    @NotEmpty(message = "ID cannot be empty")
    private String ID;

    @NotEmpty(message = "Title cannot be empty")
    private String title;

    @NotBlank(message = "Instructor cannot be empty")
    private String instructor;

    @NotNull(message = "Hours cannot be empty")
    @Positive(message = "Hours must be positive")
    private Integer hours;

    @NotNull(message = "Available cannot be empty")
    private Boolean available;
}

