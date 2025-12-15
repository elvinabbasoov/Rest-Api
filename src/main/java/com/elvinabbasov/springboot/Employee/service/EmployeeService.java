package com.elvinabbasov.springboot.Employee.service;

import com.elvinabbasov.springboot.Employee.entity.Employee;
import com.elvinabbasov.springboot.Employee.request.EmployeeRequest;

import java.util.List;

public interface EmployeeService {

    List<Employee> findAll();


    Employee save(EmployeeRequest theEmployeeRequest);

    Employee update(long id, EmployeeRequest theEmployeeRequest);

    Employee findById(long id);

    void deleteById(long id);

    Employee convertToEmployee(long id, EmployeeRequest theEmployeeRequest);
}
