package com.nguyenlenhat.employee_dashboard_service.client;

import com.nguyenlenhat.employee_dashboard_service.model.Employee;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

// Tên này phải khớp với tên hiện trên http://localhost:8761
@FeignClient(name = "EMPLOYEE-SEARCH") 
public interface EmployeeClient {

    // Khớp với @GetMapping bên EmployeeController của service 8080
    @GetMapping("/employee")
    List<Employee> getAll();

    // Khớp với @GetMapping("/find/{id}") bên EmployeeController của service 8080
    @GetMapping("/employee/find/{id}")
    Employee getById(@PathVariable("id") Long id);
}