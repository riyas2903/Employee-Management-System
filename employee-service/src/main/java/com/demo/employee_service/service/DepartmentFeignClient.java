package com.demo.employee_service.service;

import com.demo.employee_service.dto.DepartmentResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="department-service")
public interface DepartmentFeignClient {

    @GetMapping("/api/v1/departments/{departmentId}")
    public DepartmentResponse getDepartmentById(@PathVariable Long departmentId);

}
