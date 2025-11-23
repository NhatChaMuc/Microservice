package com.nguyenlenhat.employee_dashboard_service.controller;

import com.nguyenlenhat.employee_dashboard_service.client.EmployeeClient;
import com.nguyenlenhat.employee_dashboard_service.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/dashboard/feign")
public class FeignDashboardController {

    private final EmployeeClient employeeClient;

    public FeignDashboardController(EmployeeClient employeeClient) {
        this.employeeClient = employeeClient;
    }

    // 1. API hiển thị 1 nhân viên lên UI
    @GetMapping("/{id}")
    public String getById(@PathVariable Long id, Model model) {
        Employee employee = employeeClient.getById(id);
        
        // Nếu tìm thấy thì bỏ vào List (để tái sử dụng bảng hiển thị)
        if (employee != null) {
            model.addAttribute("employees", List.of(employee));
            model.addAttribute("title", "Kết quả tìm kiếm ID: " + id);
        } else {
            model.addAttribute("employees", List.of());
            model.addAttribute("title", "Không tìm thấy nhân viên ID: " + id);
        }
        return "dashboard"; // Trả về file dashboard.html
    }

    // 2. API hiển thị TẤT CẢ nhân viên lên UI
    @GetMapping("/all")
    public String getAll(Model model) {
        List<Employee> list = employeeClient.getAll();
        
        model.addAttribute("employees", list);
        model.addAttribute("title", "Danh sách tất cả nhân viên");
        
        return "dashboard"; // Trả về file dashboard.html
    }
}