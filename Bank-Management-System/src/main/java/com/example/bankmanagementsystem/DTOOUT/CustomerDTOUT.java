package com.example.bankmanagementsystem.DTOOUT;

import com.example.bankmanagementsystem.Model.Account;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.Set;

@Setter
@Getter
@AllArgsConstructor
public class CustomerDTOUT {
    private String username;
    private String name;
    private String email;
    private String phoneNumber;
    private List<Account> accounts;
}
