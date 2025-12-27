package com.elvinabbasov.springboot.Employee.service;

import com.elvinabbasov.springboot.Employee.repository.EmployeeRepository;
import com.elvinabbasov.springboot.Employee.entity.Employee;
import com.elvinabbasov.springboot.Employee.request.EmployeeRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository theEmployeeRepository) {
        employeeRepository = theEmployeeRepository;
    }

    @Override
    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }

    @Transactional
    @Override
    public Employee save(EmployeeRequest theEmployeeRequest) {
        Employee theEmployee = convertToEmployee(0, theEmployeeRequest);
        return employeeRepository.save(theEmployee);
    }

    @Transactional
    @Override
    public Employee update(long id, EmployeeRequest theEmployeeRequest) {
        Employee theEmployee = convertToEmployee(id, theEmployeeRequest);
        return employeeRepository.save(theEmployee);
    }

    @Override
    public Employee findById(long id) {
        Optional<Employee> result = employeeRepository.findById(id);

        Employee theEmployee = null;
        if (result.isPresent()) {
            theEmployee = result.get();
        }
        else {
            throw new RuntimeException("bele id de bisey yoxdu - " + id);
        }
        return theEmployee;
    }

    @Override
    public void deleteById(long id) {

        employeeRepository.deleteById(id);
    }

    @Override
    public Employee convertToEmployee(long id, EmployeeRequest theEmployeeRequest) {
        return new Employee(theEmployeeRequest.getEmail(),
                theEmployeeRequest.getFirstName(),
                id,
                theEmployeeRequest.getLastName());
    }
}
