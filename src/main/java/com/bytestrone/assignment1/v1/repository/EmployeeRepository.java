package com.bytestrone.assignment1.v1.repository;

import com.bytestrone.assignment1.v1.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
