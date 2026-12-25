package com.example.demo.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Instructor {


        @NotBlank(message = "ID cannot be empty")
        private String ID;

        @NotBlank(message = "Name cannot be empty")
        private String name;

        @NotBlank(message = "Email cannot be empty")
        @Email(message = "Email must be valid")
        private String email;

        @NotBlank(message = "Specialization cannot be empty")
        private String specialization;

        @NotNull(message = "Experience cannot be empty")
        @PositiveOrZero(message = "Experience cannot be negative")
        private Integer experience;
    }

