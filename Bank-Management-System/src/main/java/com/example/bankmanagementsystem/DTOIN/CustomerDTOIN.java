package com.example.bankmanagementsystem.DTOIN;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerDTOIN {
    @NotEmpty(message = "Username cannot be null")
    private String username;

    @NotEmpty(message = "Password cannot be null")
    private String password;

    @NotEmpty(message = "Name cannot be null")
    private String name;

    @NotEmpty(message = "Email cannot be null")
    @Email(message = "Email must be valid")
    private String email;

    @NotNull(message = "Phone number cannot be null")
    @Pattern(
            regexp = "^05\\d{8}$",
            message = "Phone number must start with 05 and be 10 digits long"
    )
    private String phoneNumber;
}