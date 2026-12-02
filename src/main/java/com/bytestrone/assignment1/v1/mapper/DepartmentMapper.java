package com.bytestrone.assignment1.v1.mapper;


import com.bytestrone.assignment1.v1.dto.DepartmentDTO;
import com.bytestrone.assignment1.v1.entity.Department;

public class DepartmentMapper {

    // Convert Department JPA Entity into DepartmentDto
    public static DepartmentDTO mapToDepartmentDto(Department department){
        DepartmentDTO departmentDto = new DepartmentDTO(
                department.getId(),
                department.getDepartmentName(),
                department.getDepartmentCode()
        );
        return departmentDto;
    }

    // Convert DepartmentDto into Department JPA Entity
    public static Department mapToDepartment(DepartmentDTO departmentDto){
        Department department = new Department(
                departmentDto.getId(),
                departmentDto.getDepartmentName(),
                departmentDto.getDepartmentCode()
        );
        return department;
    }
}