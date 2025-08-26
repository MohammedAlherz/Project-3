package com.example.bankmanagementsystem.Service;


import com.example.bankmanagementsystem.Api.ApiException;
import com.example.bankmanagementsystem.DTOOUT.CustomerDTOUT;
import com.example.bankmanagementsystem.DTOOUT.EmployeeDTOOUT;
import com.example.bankmanagementsystem.Model.Account;
import com.example.bankmanagementsystem.Model.Customer;
import com.example.bankmanagementsystem.Model.Employee;
import com.example.bankmanagementsystem.Model.User;
import com.example.bankmanagementsystem.Repository.AccountRepository;
import com.example.bankmanagementsystem.Repository.AuthRepository;
import com.example.bankmanagementsystem.Repository.CustomerRepository;
import com.example.bankmanagementsystem.Repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AuthRepository authRepository;
    private final EmployeeRepository employeeRepository;
    private final CustomerRepository customerRepository;
    private final AccountRepository accountRepository;
    public List<User> getAllUsers() {
        return authRepository.findAll();
    }

    public List<?> getAllUserByRole(String role){
        if (role == null || role.trim().isEmpty()) {
            throw new ApiException("Role cannot be null or empty");
        }

        if (!role.matches("^(ADMIN|EMPLOYEE|CUSTOMER)$")) {
            throw new ApiException("Invalid role. Must be ADMIN, EMPLOYEE, or CUSTOMER");
        }

        List<User> users = authRepository.findUserByRole(role);


        if ("EMPLOYEE".equals(role)) {
            return users.stream()
                    .map(user -> {
                        Employee employee = employeeRepository.getEmployeeByUser(user);
                        List<Account> employeeAccounts = accountRepository.getAccountByEmployee(employee);
                        return new EmployeeDTOOUT(
                                user.getUsername(),
                                user.getName(),
                                user.getEmail(),
                                employee.getPosition(),
                                employee.getSalary(),
                                employeeAccounts
                        );
                    })
                    .collect(Collectors.toList());
        } else if ("CUSTOMER".equals(role)) {
            return users.stream()
                    .map(user -> {
                        Customer customer = customerRepository.getCustomerByUser(user);
                        List<Account> customerAccounts = accountRepository.getAccountByCustomer(customer);
                        return new CustomerDTOUT(
                                user.getUsername(),
                                user.getName(),
                                user.getEmail(),
                                customer.getPhoneNumber(),
                                customerAccounts
                        );
                    })
                    .collect(Collectors.toList());
        } else {
            // For ADMIN role, return basic user info
            return users.stream()
                    .map(user -> new Object() {
                        public String getUsername() { return user.getUsername(); }
                        public String getName() { return user.getName(); }
                        public String getEmail() { return user.getEmail(); }
                        public String getRole() { return user.getRole(); }
                    })
                    .collect(Collectors.toList());
        }
    }

}

