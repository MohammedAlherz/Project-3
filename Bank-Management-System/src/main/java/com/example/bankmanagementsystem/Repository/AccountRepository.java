package com.example.bankmanagementsystem.Repository;

import com.example.bankmanagementsystem.Model.Account;
import com.example.bankmanagementsystem.Model.Customer;
import com.example.bankmanagementsystem.Model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AccountRepository extends JpaRepository<Account,Integer> {
    List<Account> getAccountByEmployee(Employee employee);

    List<Account> getAccountByCustomer(Customer customer);

    Account findAccountByEmployee(Employee employee);

    Account findAccountByCustomer(Customer customer);

    Account findAccountById(Integer id);
}
