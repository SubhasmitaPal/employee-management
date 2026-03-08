package com.example.employeemanagement.service;

import java.util.List;
import org.springframework.data.domain.Page;
import com.example.employeemanagement.entity.Employee;

public interface EmployeeService {

    Employee createEmployee(Employee employee);

    List<Employee> getAllEmployees();

    Employee getEmployeeById(Long id);

    Employee updateEmployee(Long id, Employee employee);

    void deleteEmployee(Long id);

    Page<Employee> getEmployeesWithPagination(int page, int size);

    Page<Employee> getEmployeesWithSorting(int page, int size, String field, String direction);
}
