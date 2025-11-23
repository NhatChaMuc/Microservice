package com.nguyenlenhat.employee_dashboard_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients; // <-- IMPORT DÒNG NÀY
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients // <-- THÊM DÒNG NÀY
public class EmployeeDashboardApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmployeeDashboardApplication.class, args);
    }
    
    // Bean RestTemplate này vẫn giữ nguyên để phục vụ cho controller cũ
    @Bean
    @LoadBalanced
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}