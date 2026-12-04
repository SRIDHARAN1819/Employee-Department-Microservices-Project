package com.company.department.controller;

import com.company.department.dto.DepartmentRequestDto;
import com.company.department.dto.DepartmentResponseDto;
import com.company.department.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {
    private final DepartmentService service;

    public DepartmentController(DepartmentService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DepartmentResponseDto createDepartment(@Valid @RequestBody DepartmentRequestDto request) {
        return service.createDepartment(request);
    }

    @GetMapping
    public List<DepartmentResponseDto> getAllDepartments() {
        return service.getAllDepartments();
    }

    @GetMapping("/{id}")
    public DepartmentResponseDto getDepartmentById(@PathVariable Long id) {
        return service.getDepartmentById(id);
    }
}
