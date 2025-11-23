package com.nguyenlenhat.employee_service.service;

import com.nguyenlenhat.employee_service.model.Employee;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class EmployeeService {

    private final Map<Long, Employee> employees = new HashMap<>();

    public EmployeeService() {
        // Dữ liệu mẫu mới dựa trên JSON của bạn
        employees.put(1L, new Employee(1L, "Shamik Mitra", "Java", "Architect", "Cognizant"));
        
        // Thêm một vài dữ liệu mẫu khác cho phong phú
        employees.put(2L, new Employee(2L, "Natsuki", "UI/UX", "Designer", "Google"));
        employees.put(3L, new Employee(3L, "Kazuha", "Management", "Manager", "Facebook"));
    }

    public Employee findById(Long id) {
        return employees.get(id);
    }

    public Collection<Employee> findAll() {
        return employees.values();
    }
}