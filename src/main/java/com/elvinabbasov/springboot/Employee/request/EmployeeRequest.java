package com.elvinabbasov.springboot.Employee.request;

import jakarta.validation.constraints.*;

public class EmployeeRequest {

    @NotBlank(message = "firstname olmalidie qaqa")
    @Size(min = 2 , max = 40)
    private String firstName;

    @NotBlank(message = "lastname olmalidie qaqa")
    @Size(min = 2 , max = 40)
    private String lastName;

    @NotBlank(message = "email olmalidie qaqa")
    @Email
    private String email;

    public EmployeeRequest(String email, String firstName, String lastName) {
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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
}
