package com.bytestrone.assignment1.v1.service.impl;

import com.bytestrone.assignment1.v1.dto.DepartmentDTO;
import com.bytestrone.assignment1.v1.entity.Department;
import com.bytestrone.assignment1.v1.exception.ResourceNotFoundException;
import com.bytestrone.assignment1.v1.mapper.DepartmentMapper;
import com.bytestrone.assignment1.v1.repository.DepartmentRepository;
import com.bytestrone.assignment1.v1.service.DepartmentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    @Override
    public DepartmentDTO createDepartment(DepartmentDTO departmentDTO) {
        Department department = DepartmentMapper.mapToDepartment(departmentDTO);
        return DepartmentMapper.mapToDepartmentDto(departmentRepository.save(department));
    }

    @Override
    public DepartmentDTO getDepartmentById(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + id));
        return DepartmentMapper.mapToDepartmentDto(department);
    }

    @Override
    public List<DepartmentDTO> getAllDepartments() {
        return departmentRepository.findAll().stream()
                .map(DepartmentMapper::mapToDepartmentDto)
                .toList();
    }

    @Override
    public DepartmentDTO updateDepartment(Long departmentId, DepartmentDTO updateDepartmentDTO) {
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + departmentId));

        department.setDepartmentName(updateDepartmentDTO.getDepartmentName());
        department.setDepartmentCode(updateDepartmentDTO.getDepartmentCode());

        return DepartmentMapper.mapToDepartmentDto(departmentRepository.save(department));
    }
}
