package com.example.bankmanagementsystem.Service;

import com.example.bankmanagementsystem.Api.ApiException;
import com.example.bankmanagementsystem.DTOIN.CustomerDTOIN;
import com.example.bankmanagementsystem.DTOIN.EmployeeDTOIN;
import com.example.bankmanagementsystem.DTOOUT.EmployeeDTOOUT;
import com.example.bankmanagementsystem.Model.Account;
import com.example.bankmanagementsystem.Model.Customer;
import com.example.bankmanagementsystem.Model.Employee;
import com.example.bankmanagementsystem.Model.User;
import com.example.bankmanagementsystem.Repository.AccountRepository;
import com.example.bankmanagementsystem.Repository.AuthRepository;
import com.example.bankmanagementsystem.Repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final AuthRepository authRepository;
    private final AccountRepository accountRepository;
    public EmployeeDTOOUT getEmployeeById(Integer userId){
        User user = authRepository.findUserById(userId);

        if(user == null){
            throw new ApiException("Authentication required. Please log in to access employee information");
        }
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
    }

    public void registerEmployee(EmployeeDTOIN employeeDTO) {
        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        User user = new User();
        user.setUsername(employeeDTO.getUsername());
        user.setPassword(passwordEncoder.encode(employeeDTO.getPassword()));
        user.setName(employeeDTO.getName());
        user.setEmail(employeeDTO.getEmail());
        user.setRole("EMPLOYEE");

        User savedUser = authRepository.save(user);

        Employee employee = new Employee();
        employee.setPosition(employeeDTO.getPosition());
        employee.setSalary(employeeDTO.getSalary());
        employee.setUser(savedUser);

        employeeRepository.save(employee);
    }

    public void updateEmployee(Integer userid, EmployeeDTOIN employeeDTOIN){
        User olduser = authRepository.findUserById(userid);

        if(olduser == null){
            throw new ApiException("Authentication failed. Unable to verify employee identity for update");
        }

        Employee oldEmployee = employeeRepository.getEmployeeByUser(olduser);
        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

        olduser.setUsername(employeeDTOIN.getUsername());
        olduser.setPassword(passwordEncoder.encode(employeeDTOIN.getPassword()));
        olduser.setEmail(employeeDTOIN.getEmail());
        olduser.setName(employeeDTOIN.getName());

        authRepository.save(olduser);

        oldEmployee.setPosition(employeeDTOIN.getPosition());
        oldEmployee.setSalary(employeeDTOIN.getSalary());
        employeeRepository.save(oldEmployee);
    }

    public void deleteEmployee(Integer userId){
        User user = authRepository.findUserById(userId);

        if(user == null){
            throw new ApiException("Authentication required to delete employee account");
        }

        authRepository.delete(user);
    }
}
