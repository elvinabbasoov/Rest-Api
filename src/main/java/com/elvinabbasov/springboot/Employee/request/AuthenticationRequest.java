package com.elvinabbasov.springboot.Employee.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public class AuthenticationRequest {

    @NotEmpty(message = "Email is mandotory")
    @Email(message = "Invalid email format")
    private String email;

    @NotEmpty(message = "Password is mandotory")
    @Size(min = 8, max = 30)
    private String password;

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}
