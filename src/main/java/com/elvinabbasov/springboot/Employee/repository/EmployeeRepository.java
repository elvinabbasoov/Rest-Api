package com.elvinabbasov.springboot.Employee.repository;

import com.elvinabbasov.springboot.Employee.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
