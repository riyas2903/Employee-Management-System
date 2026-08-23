package com.demo.employee_service.controller;

import com.demo.employee_service.entity.Employee;
import com.demo.employee_service.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/api/v1/employees")
    public Employee createEmployee(@Valid @RequestBody Employee employee){
        return employeeService.createEmployee(employee);
    }

    @GetMapping("/api/v1/employees")
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    @GetMapping("/api/v1/employees/{id}")
    public Employee getAllEmployees(@PathVariable Long id) {
        return employeeService.getEmployeeById(id);
    }

    @PutMapping("/api/v1/employees/{id}")
    public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee employee){
        return employeeService.updateEmployee(id, employee);
    }

    //Patch
    @PatchMapping("/api/v1/employees/{id}")
    public Employee patchEmployee(@PathVariable Long id, @RequestBody Employee employee){
        return employeeService.patchEmployee(id, employee);
    }


    @DeleteMapping("/api/v1/employees/{id}")
    public void deleteEmployee(@PathVariable Long id){
        employeeService.deleteEmployee(id);
    }

}
