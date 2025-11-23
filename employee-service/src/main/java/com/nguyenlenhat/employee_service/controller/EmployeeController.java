package com.nguyenlenhat.employee_service.controller;

import com.nguyenlenhat.employee_service.model.Employee;
import com.nguyenlenhat.employee_service.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    /**
     * Dòng này đã được sửa từ @GetMapping("/{id}")
     * thành @GetMapping("/find/{id}")
     * để khớp với đường dẫn bạn muốn: /employee/find/1
     */
    @GetMapping("/find/{id}")
    public Employee getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping
    public Collection<Employee> getAll() {
        return service.findAll();
    }
}