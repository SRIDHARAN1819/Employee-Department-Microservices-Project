package com.company.department.service;

import com.company.department.dto.DepartmentRequestDto;
import com.company.department.dto.DepartmentResponseDto;
import java.util.List;

public interface DepartmentService {
    DepartmentResponseDto createDepartment(DepartmentRequestDto request);
    List<DepartmentResponseDto> getAllDepartments();
    DepartmentResponseDto getDepartmentById(Long id);
}
