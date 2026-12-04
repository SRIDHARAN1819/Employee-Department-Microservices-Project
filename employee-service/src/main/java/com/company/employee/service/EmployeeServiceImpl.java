package com.company.employee.service;

import com.company.employee.client.DepartmentClient;
import com.company.employee.dto.DepartmentResponseDto;
import com.company.employee.dto.EmployeeEventDto;
import com.company.employee.dto.EmployeeRequestDto;
import com.company.employee.dto.EmployeeResponseDto;
import com.company.employee.entity.Employee;
import com.company.employee.repository.EmployeeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service

public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository repository;
    private final DepartmentClient departmentClient;
    private final EmployeeMessageProducer messageProducer;
    private final EmployeeKafkaProducer kafkaProducer;

    public EmployeeServiceImpl(EmployeeRepository repository, DepartmentClient departmentClient,
            EmployeeMessageProducer messageProducer, EmployeeKafkaProducer kafkaProducer) {
        this.repository = repository;
        this.departmentClient = departmentClient;
        this.messageProducer = messageProducer;
        this.kafkaProducer = kafkaProducer;
    }

    @Override
    public EmployeeResponseDto createEmployee(EmployeeRequestDto request) {

        DepartmentResponseDto department = departmentClient.getDepartmentById(request.getDepartmentId());

        if (repository.existsByEmailIgnoreCase(request.getEmail().trim())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Employee email already exists");
        }

        Employee employee = new Employee(
                request.getName().trim(),
                request.getEmail().trim(),
                department.getId());

        Employee saved = repository.save(employee);

        // RabbitMQ message send
        messageProducer.sendEmployeeCreatedMessage(
                new EmployeeEventDto(
                        saved.getId(),
                        saved.getName(),
                        saved.getEmail(),
                        saved.getDepartmentId()));

        kafkaProducer.sendEmployeeEvent(
                new EmployeeEventDto(
                        saved.getId(),
                        saved.getName(),
                        saved.getEmail(),
                        saved.getDepartmentId()));
        return toDto(saved, department.getName());
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeResponseDto> getAllEmployees() {
        return repository.findAll().stream()
                .map(employee -> {
                    DepartmentResponseDto department = departmentClient.getDepartmentById(employee.getDepartmentId());
                    return toDto(employee, department.getName());
                })
                .toList();
    }

    private EmployeeResponseDto toDto(Employee employee, String departmentName) {
        return new EmployeeResponseDto(
                employee.getId(),
                employee.getName(),
                employee.getEmail(),
                employee.getDepartmentId(),
                departmentName);
    }
}
