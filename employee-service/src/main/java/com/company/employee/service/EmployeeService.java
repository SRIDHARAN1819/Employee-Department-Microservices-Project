package com.company.employee.service;

import com.company.employee.dto.EmployeeRequestDto;
import com.company.employee.dto.EmployeeResponseDto;
import java.util.List;

public interface EmployeeService {
    EmployeeResponseDto createEmployee(EmployeeRequestDto request);
    List<EmployeeResponseDto> getAllEmployees();
}
