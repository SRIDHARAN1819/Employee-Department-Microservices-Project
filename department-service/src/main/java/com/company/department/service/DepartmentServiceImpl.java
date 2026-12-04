package com.company.department.service;

import com.company.department.dto.DepartmentRequestDto;
import com.company.department.dto.DepartmentResponseDto;
import com.company.department.entity.Department;
import com.company.department.repository.DepartmentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {
    private final DepartmentRepository repository;

    public DepartmentServiceImpl(DepartmentRepository repository) {
        this.repository = repository;
    }

    @Override
    public DepartmentResponseDto createDepartment(DepartmentRequestDto request) {
        if (repository.existsByNameIgnoreCase(request.getName().trim())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Department already exists");
        }
        Department department = new Department(
                request.getName().trim(),
                request.getDescription()
        );
        return toDto(repository.save(department));
    }

    @Override
    public List<DepartmentResponseDto> getAllDepartments() {
        return repository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    public DepartmentResponseDto getDepartmentById(Long id) {
        Department department = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Department not found"));
        return toDto(department);
    }

    private DepartmentResponseDto toDto(Department department) {
        return new DepartmentResponseDto(
                department.getId(),
                department.getName(),
                department.getDescription()
        );
    }
}
