package com.company.employee.dto;

public class EmployeeResponseDto {
    private Long id;
    private String name;
    private String email;
    private Long departmentId;
    private String departmentName;

    public EmployeeResponseDto() {}

    public EmployeeResponseDto(Long id, String name, String email, Long departmentId, String departmentName) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.departmentId = departmentId;
        this.departmentName = departmentName;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public Long getDepartmentId() { return departmentId; }
    public String getDepartmentName() { return departmentName; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setDepartmentId(Long departmentId) { this.departmentId = departmentId; }
    public void setDepartmentName(String departmentName) { this.departmentName = departmentName; }
}
