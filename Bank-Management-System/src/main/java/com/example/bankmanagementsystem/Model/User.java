package com.example.bankmanagementsystem.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Check;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Check(constraints = "role IN ('ADMIN', 'CUSTOMER', 'EMPLOYEE')")
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Username can not be null")
    @Size(min = 4, max = 10, message = "Username should be between 4 and 10 character")
    @Column(columnDefinition = "varchar(10) unique not null")
    private String username;

    @NotEmpty(message = "Password can not be null")
    @Size(min = 6, max = 255, message = "Password should be between 6 and 255 character")
    @Column(columnDefinition = "varchar(255) not null")
    private String password;

    @NotEmpty(message = "Name can not be null")
    @Size(min = 2, max = 20,message = "Name should be between 2 and 20 character")
    @Column(columnDefinition = "varchar(20) not null")
    private String name;

    @NotEmpty(message = "Email should not be null")
    @Email(message = "Email should be valid email")
    @Column(columnDefinition = "varchar(255) unique not null")
    private String email;

    @NotEmpty(message = "Role can not be null")
    @Pattern(
            regexp = "^(ADMIN|EMPLOYEE|CUSTOMER)$",
            message = "Role must be one of: ADMIN, CUSTOMER, EMPLOYEE"
    )
    @Column(columnDefinition = "varchar(10) not null")
    private String role;


    @OneToOne(cascade = CascadeType.ALL, mappedBy = "user")
    @PrimaryKeyJoinColumn
    @JsonIgnore
    private Employee employee;

    @OneToOne(cascade = CascadeType.ALL, mappedBy = "user")
    @PrimaryKeyJoinColumn
    @JsonIgnore
    private Customer customer;


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.singleton(new SimpleGrantedAuthority(this.role));
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
