package com.nguyenlenhat.employee_service.model;

public class Employee {
    private Long employeeId; // Đổi từ id
    private String name;
    private String practiceArea; // Trường mới
    private String designation;  // Đổi từ position
    private String companyInfo;  // Đổi từ department

    public Employee() {}

    public Employee(Long employeeId, String name, String practiceArea, String designation, String companyInfo) {
        this.employeeId = employeeId;
        this.name = name;
        this.practiceArea = practiceArea;
        this.designation = designation;
        this.companyInfo = companyInfo;
    }

    // Getters
    public Long getEmployeeId() { return employeeId; }
    public String getName() { return name; }
    public String getPracticeArea() { return practiceArea; }
    public String getDesignation() { return designation; }
    public String getCompanyInfo() { return companyInfo; }

    // Setters
    public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }
    public void setName(String name) { this.name = name; }
    public void setPracticeArea(String practiceArea) { this.practiceArea = practiceArea; }
    public void setDesignation(String designation) { this.designation = designation; }
    public void setCompanyInfo(String companyInfo) { this.companyInfo = companyInfo; }
}