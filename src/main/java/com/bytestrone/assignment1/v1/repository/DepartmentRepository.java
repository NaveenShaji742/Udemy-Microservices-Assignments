package com.bytestrone.assignment1.v1.repository;

import com.bytestrone.assignment1.v1.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
