package com.company.department.dto;

public class EmployeeEventDto {

    private Long id;
    private String name;
    private String email;
    private Long departmentId;

    public EmployeeEventDto() {
    }

    public EmployeeEventDto(Long id, String name, String email, Long departmentId) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.departmentId = departmentId;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Long getDepartmentId() {
        return departmentId;
    }
}