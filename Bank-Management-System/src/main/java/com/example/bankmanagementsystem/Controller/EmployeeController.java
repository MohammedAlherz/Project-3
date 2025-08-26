package com.example.bankmanagementsystem.Controller;

import com.example.bankmanagementsystem.Api.ApiResponse;
import com.example.bankmanagementsystem.DTOIN.CustomerDTOIN;
import com.example.bankmanagementsystem.DTOIN.EmployeeDTOIN;
import com.example.bankmanagementsystem.Model.Customer;
import com.example.bankmanagementsystem.Model.Employee;
import com.example.bankmanagementsystem.Model.User;
import com.example.bankmanagementsystem.Service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/employee")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping("/get-info")
    public ResponseEntity<?> getEmployeeInfo(@AuthenticationPrincipal User user){
        return ResponseEntity.status(200).body(employeeService.getEmployeeById(user.getId()));
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerEmployee(@Valid @RequestBody EmployeeDTOIN employeeDTOIN){
        employeeService.registerEmployee(employeeDTOIN);
        return ResponseEntity.status(200).body(new ApiResponse("Employee Registered Successfully"));
    }


    @PutMapping("/update")
    public ResponseEntity<?> updateEmployee(@AuthenticationPrincipal User user, @Valid @RequestBody EmployeeDTOIN employeeDTOIN){
        employeeService.updateEmployee(user.getId(), employeeDTOIN);
        return ResponseEntity.status(200).body(new ApiResponse("Employee Updated Successfully"));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteEmployee(@AuthenticationPrincipal User user){
        employeeService.deleteEmployee(user.getId());
        return ResponseEntity.status(200).body(new ApiResponse("Employee Deleted Successfully"));
    }
}
