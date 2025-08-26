package com.example.bankmanagementsystem.Controller;

import com.example.bankmanagementsystem.Api.ApiResponse;
import com.example.bankmanagementsystem.DTOIN.CustomerDTOIN;
import com.example.bankmanagementsystem.Model.Customer;
import com.example.bankmanagementsystem.Model.User;
import com.example.bankmanagementsystem.Service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @GetMapping("/get-info")
    public ResponseEntity<?> getCustomerInfo(@AuthenticationPrincipal User user){
        return ResponseEntity.status(200).body(customerService.getCustomerById(user.getId()));
    }


    @PostMapping("/register")
    public ResponseEntity<?> registerCustomer(@Valid @RequestBody CustomerDTOIN customerDTOIN){
        customerService.registerEmployee(customerDTOIN);
        return ResponseEntity.status(200).body(new ApiResponse("Customer Registered Successfully"));

    }

    @PutMapping("/update")
    public ResponseEntity<?> updateCustomer(@AuthenticationPrincipal User user, @Valid @RequestBody CustomerDTOIN customerDTOIN){
        customerService.updateCustomer(user.getId(), customerDTOIN);
        return ResponseEntity.status(200).body(new ApiResponse("Customer Updated Successfully"));
    }
    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteCustomer(@AuthenticationPrincipal User user){
        customerService.deleteCustomer(user.getId());
        return ResponseEntity.status(200).body(new ApiResponse("Customer Deleted Successfully"));
    }
}
