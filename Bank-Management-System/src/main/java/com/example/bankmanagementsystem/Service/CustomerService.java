package com.example.bankmanagementsystem.Service;

import com.example.bankmanagementsystem.Api.ApiException;
import com.example.bankmanagementsystem.DTOIN.CustomerDTOIN;
import com.example.bankmanagementsystem.DTOIN.EmployeeDTOIN;
import com.example.bankmanagementsystem.DTOOUT.CustomerDTOUT;
import com.example.bankmanagementsystem.DTOOUT.EmployeeDTOOUT;
import com.example.bankmanagementsystem.Model.Account;
import com.example.bankmanagementsystem.Model.Customer;
import com.example.bankmanagementsystem.Model.Employee;
import com.example.bankmanagementsystem.Model.User;
import com.example.bankmanagementsystem.Repository.AccountRepository;
import com.example.bankmanagementsystem.Repository.AuthRepository;
import com.example.bankmanagementsystem.Repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final AuthRepository authRepository;
    private final AccountRepository accountRepository;
    public CustomerDTOUT getCustomerById(Integer userId){
        User user = authRepository.findUserById(userId);

        if(user == null){
            throw new ApiException("Authentication required. Please log in to access customer information");
        }


        Customer customer = customerRepository.getCustomerByUser(user);
        List<Account> customerAccounts = accountRepository.getAccountByCustomer(customer);
        return new CustomerDTOUT(
                user.getUsername(),
                user.getName(),
                user.getEmail(),
                customer.getPhoneNumber(),
                customerAccounts
        );
    }

    public void registerEmployee(CustomerDTOIN customerDTO) {
        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        User user = new User();
        user.setUsername(customerDTO.getUsername());
        user.setPassword(passwordEncoder.encode(customerDTO.getPassword()));
        user.setName(customerDTO.getName());
        user.setEmail(customerDTO.getEmail());
        user.setRole("CUSTOMER");

        User savedUser = authRepository.save(user);

        Customer customer = new Customer();
        customer.setPhoneNumber(customerDTO.getPhoneNumber());
        customer.setUser(savedUser);

        customerRepository.save(customer);
    }

    public void updateCustomer(Integer userid, CustomerDTOIN customerDTOIN){
        User olduser = authRepository.findUserById(userid);

        if(olduser == null){
            throw new ApiException("Authentication failed. Unable to verify user identity for update");
        }

        Customer oldCustomer = customerRepository.getCustomerByUser(olduser);
        BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

        olduser.setUsername(customerDTOIN.getUsername());
        olduser.setPassword(passwordEncoder.encode(customerDTOIN.getPassword()));
        olduser.setEmail(customerDTOIN.getEmail());
        olduser.setName(customerDTOIN.getName());

        authRepository.save(olduser);

        oldCustomer.setPhoneNumber(customerDTOIN.getPhoneNumber());
        customerRepository.save(oldCustomer);
    }

    public void deleteCustomer(Integer userId){
        User user = authRepository.findUserById(userId);

        if(user == null){
            throw new ApiException("Authentication required to delete customer account");
        }

        authRepository.delete(user);
    }

}
