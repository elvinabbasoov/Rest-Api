package com.elvinabbasov.springboot.Employee.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public class RegisterRequest {

    @NotEmpty(message = "firstname bos olammaz")
    @Size(min = 8, max = 30)
    private String firstName;

    @NotEmpty(message = "lastname bos olammaz")
    @Size(min = 8, max = 30)
    private String lastName;

    @NotEmpty(message = "email bos olammaz")
    @Email
    private String email;

    @NotEmpty(message = "password bos olammaz")
    @Size(min = 8, max = 30)
    private String password;

    public RegisterRequest(String firstName, String lastName, String email, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
