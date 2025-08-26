package com.example.bankmanagementsystem.DTOIN;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTOIN {

    @NotEmpty(message = "Username cannot be null")
    private String username;

    @NotEmpty(message = "Password cannot be null")
    private String password;

    @NotEmpty(message = "Name cannot be null")
    private String name;

    @NotEmpty(message = "Email cannot be null")
    @Email(message = "Email must be valid")
    private String email;


    @NotEmpty(message = "Position cannot be null")
    private String position;

    @NotNull(message = "Salary cannot be null")
    @PositiveOrZero(message = "Salary must be zero or positive")
    private Double salary;
}
