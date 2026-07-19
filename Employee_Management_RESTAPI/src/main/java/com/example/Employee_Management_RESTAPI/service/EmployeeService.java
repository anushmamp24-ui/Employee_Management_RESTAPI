package com.example.Employee_Management_RESTAPI.service;

import com.example.Employee_Management_RESTAPI.dto.EmployeeRequest;
import com.example.Employee_Management_RESTAPI.dto.EmployeeResponse;
import com.example.Employee_Management_RESTAPI.entity.Employee;
import com.example.Employee_Management_RESTAPI.exception.DuplicateEmailException;
import com.example.Employee_Management_RESTAPI.exception.EmployeeNotFoundException;
import com.example.Employee_Management_RESTAPI.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public EmployeeResponse createEmployee(EmployeeRequest request) {

        if (repository.existsByEmail(request.getEmail())) {
            throw new DuplicateEmailException("Email already exists");
        }

        Employee employee = new Employee();

        employee.setName(request.getName());
        employee.setEmail(request.getEmail());
        employee.setPhoneNumber(request.getPhoneNumber());
        employee.setDepartment(request.getDepartment());
        employee.setDesignation(request.getDesignation());
        employee.setSalary(request.getSalary());
        employee.setStatus(request.getStatus());

        Employee savedEmployee = repository.save(employee);

        return mapToResponse(savedEmployee);
    }

    public List<EmployeeResponse> getAllEmployees() {

        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public EmployeeResponse getEmployeeById(Long id) {

        Employee employee = repository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException(
                                "Employee not found with id : " + id));

        return mapToResponse(employee);
    }

    public EmployeeResponse updateEmployee(Long id,
                                           EmployeeRequest request) {

        Employee employee = repository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException(
                                "Employee not found with id : " + id));

        if (!employee.getEmail().equals(request.getEmail())
                && repository.existsByEmail(request.getEmail())) {

            throw new DuplicateEmailException("Email already exists");
        }

        employee.setName(request.getName());
        employee.setEmail(request.getEmail());
        employee.setPhoneNumber(request.getPhoneNumber());
        employee.setDepartment(request.getDepartment());
        employee.setDesignation(request.getDesignation());
        employee.setSalary(request.getSalary());
        employee.setStatus(request.getStatus());

        Employee updatedEmployee = repository.save(employee);

        return mapToResponse(updatedEmployee);
    }

    public void deleteEmployee(Long id) {

        Employee employee = repository.findById(id)
                .orElseThrow(() ->
                        new EmployeeNotFoundException(
                                "Employee not found with id : " + id));

        repository.delete(employee);
    }

    private EmployeeResponse mapToResponse(Employee employee) {

        EmployeeResponse response = new EmployeeResponse();

        response.setId(employee.getId());
        response.setName(employee.getName());
        response.setEmail(employee.getEmail());
        response.setPhoneNumber(employee.getPhoneNumber());
        response.setDepartment(employee.getDepartment());
        response.setDesignation(employee.getDesignation());
        response.setSalary(employee.getSalary());
        response.setStatus(employee.getStatus());
        response.setCreatedAt(employee.getCreatedAt());
        response.setUpdatedAt(employee.getUpdatedAt());

        return response;
    }

    public List<EmployeeResponse> searchEmployees(String keyword) {

        List<Employee> employees =
                repository.findByNameContainingIgnoreCase(keyword);

        if (employees.isEmpty()) {
            employees =
                    repository.findByDepartmentContainingIgnoreCase(keyword);
        }

        return employees.stream()
                .map(this::mapToResponse)
                .toList();
    }
}