package com.example.demo.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Student {
    @NotBlank(message = "ID cannot be empty")
    private String ID;

    @NotBlank(message = "Name cannot be empty")
    private String name;

    @NotNull(message = "Age cannot be empty")
    @Positive(message = "Age must be positive")
    private Integer age;

    @NotBlank(message = "Major cannot be empty")
    private String major;

    @NotNull(message = "GPA cannot be empty")
    @DecimalMin(value = "0.0")
    @DecimalMax(value = "5.0")
    private Double GPA;
}
