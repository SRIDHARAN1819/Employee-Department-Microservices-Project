package com.company.employee.controller;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import com.company.employee.dto.EmployeeRequestDto;
import com.company.employee.dto.EmployeeResponseDto;
import com.company.employee.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @CacheEvict(value = "employees", allEntries = true)
    public EmployeeResponseDto createEmployee(@Valid @RequestBody EmployeeRequestDto request) {
        return service.createEmployee(request);
    }

    @GetMapping
    @Cacheable(value = "employees", key = "'all'")
    public List<EmployeeResponseDto> getAllEmployees() {
        return service.getAllEmployees();
    }
}
