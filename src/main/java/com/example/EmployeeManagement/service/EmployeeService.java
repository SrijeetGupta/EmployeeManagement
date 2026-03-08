package com.example.EmployeeManagement.service;

import com.example.EmployeeManagement.entity.Employee;
import org.springframework.data.domain.Page;

public interface EmployeeService {

    Employee createEmployee(Employee employee);

    Page<Employee> getAllEmployees(int page, int size, String sortBy, String direction);

    Employee getEmployeeById(Long id);

    Employee updateEmployee(Long id, Employee employee);

    void deleteEmployee(Long id);
}