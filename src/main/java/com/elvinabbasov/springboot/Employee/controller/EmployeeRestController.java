package com.elvinabbasov.springboot.Employee.controller;

import com.elvinabbasov.springboot.Employee.entity.Employee;
import com.elvinabbasov.springboot.Employee.request.EmployeeRequest;
import com.elvinabbasov.springboot.Employee.service.EmployeeService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Salam baxin beyenin")
@RequestMapping("/api/employees")
@RestController
public class EmployeeRestController {

    private EmployeeService employeeService;

    @Autowired
    public EmployeeRestController(EmployeeService theEmployeeService){
        employeeService = theEmployeeService;
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping
    public List<Employee> findAll() {
        return employeeService.findAll();
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable @Min(value = 1) long id) {
        Employee theEmployee = employeeService.findById(id);
        return theEmployee;
    }


    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public Employee addEmployee(@Valid @RequestBody EmployeeRequest theEmployee) {
        Employee dbEmployee= employeeService.save(theEmployee);
        return dbEmployee;
    }

    @ResponseStatus(HttpStatus.OK)
    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable @Min(value = 1) long id , @Valid @RequestBody EmployeeRequest theEmployee) {
        Employee dbEmployee = employeeService.update(id, theEmployee);
        return dbEmployee;
    }
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteEmployee(@PathVariable @Min(value = 1) long id) {
        employeeService.deleteById(id);
    }


}
