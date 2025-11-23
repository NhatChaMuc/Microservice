package com.nguyenlenhat.employee_dashboard_service.model;

public class Employee {
    private Long employeeId;
    private String name;
    private String practiceArea;
    private String designation;
    private String companyInfo;

    // Constructor rỗng là bắt buộc để thư viện JSON hoạt động
    public Employee() {}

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