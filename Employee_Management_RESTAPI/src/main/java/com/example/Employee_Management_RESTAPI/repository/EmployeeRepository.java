package com.example.Employee_Management_RESTAPI.repository;

import com.example.Employee_Management_RESTAPI.entity.Employee;
import com.example.Employee_Management_RESTAPI.entity.EmployeeStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Optional<Employee> findByEmail(String email);

    boolean existsByEmail(String email);

    Page<Employee> findByStatus(EmployeeStatus status, Pageable pageable);

    List<Employee> findByNameContainingIgnoreCase(String keyword);

    List<Employee> findByDepartmentContainingIgnoreCase(String keyword);
}