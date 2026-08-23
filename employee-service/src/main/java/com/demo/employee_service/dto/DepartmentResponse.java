package com.demo.employee_service.dto;

import lombok.Data;

@Data
public class DepartmentResponse {

        private Long id;

        private String departmentCode;

        private String name;

        private String location;

        private String managerName;
    }

