package com.bytestrone.assignment1.v1.mapper;

import com.bytestrone.assignment1.v1.dto.DepartmentDTO;
import com.bytestrone.assignment1.v1.dto.EmployeeDTO;
import com.bytestrone.assignment1.v1.entity.Department;
import com.bytestrone.assignment1.v1.entity.Employee;

public class EmployeeMapper {

    // Convert Employee JPA Entity into EmployeeDto
    public static EmployeeDTO mapToEmployeeDto(Employee employee){
        EmployeeDTO employeeDto = new EmployeeDTO(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail()
        );
        return employeeDto;
    }

    public static Employee mapToEmployee(EmployeeDTO employeeDto){
        Employee employee = new Employee(
                employeeDto.getId(),
                employeeDto.getFirstName(),
                employeeDto.getLastName(),
                employeeDto.getEmail()
        );
        return employee;
    }
}
