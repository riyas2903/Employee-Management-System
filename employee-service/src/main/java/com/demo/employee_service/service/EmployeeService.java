package com.demo.employee_service.service;

import com.demo.employee_service.dto.DepartmentResponse;
import com.demo.employee_service.entity.Employee;
import com.demo.employee_service.exception.EmployeeNotFoundException;
import com.demo.employee_service.repository.EmployeeRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentFeignClient departmentFeignClient;

    public Employee createEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Employee getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id).orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id " + id));
        return employee;
    }

    @CircuitBreaker(name="employeeServiceCircuitBreaker", fallbackMethod = "departmentFallback")
    public DepartmentResponse getDepartmentByEmployeeId(Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId).orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id " + employeeId));
        DepartmentResponse departmentResponse = departmentFeignClient.getDepartmentById(employee.getDepartmentId());
        log.info("Department Response: {}",departmentResponse);
        return departmentResponse;
    }

    public DepartmentResponse departmentFallback(Long departmentId) {
        DepartmentResponse departmentResponse= new DepartmentResponse();
        departmentResponse.setId(departmentId);
        departmentResponse.setName("Department information is currently unavailable.");
        log.error("Error occurred while fetching department for departmentId {}:",departmentId);
        return departmentResponse;
    }


    //Put
    public Employee updateEmployee(Long id, Employee employee) {
        Employee emp = employeeRepository.findById(id).orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id "+id));
        //emp.setId(employee.getId());
        emp.setFirstName(employee.getFirstName());
        emp.setLastName(employee.getLastName());
        emp.setEmail(employee.getEmail());
        emp.setPhoneNumber(employee.getPhoneNumber());
        emp.setDesignation(employee.getDesignation());
        emp.setSalary(employee.getSalary());
        emp.setDepartmentId(employee.getDepartmentId());
        emp.setJoiningDate(employee.getJoiningDate());
        return employeeRepository.save(emp);
    }

    //Patch
    public Employee patchEmployee(Long id, Employee partialEmployee) {
        Employee emp = employeeRepository.findById(id).orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id "+id));
        if (partialEmployee.getFirstName() != null) {
            emp.setFirstName(partialEmployee.getFirstName());
        }
        if (partialEmployee.getLastName() != null) {
            emp.setLastName(partialEmployee.getLastName());
        }
        if (partialEmployee.getEmail() != null) {
            emp.setEmail(partialEmployee.getEmail());
        }
        if (partialEmployee.getPhoneNumber() != null) {
            emp.setPhoneNumber(partialEmployee.getPhoneNumber());
        }
        if (partialEmployee.getDesignation() != null) {
            emp.setDesignation(partialEmployee.getDesignation());
        }
        if (partialEmployee.getSalary() != null) {
            emp.setSalary(partialEmployee.getSalary());
        }
        return employeeRepository.save(emp);
    }

    //delete
    public void deleteEmployee(Long id){
        Employee employee = employeeRepository.findById(id).orElseThrow(()->new EmployeeNotFoundException("Employee not found with id:" +id));
        employeeRepository.delete(employee);
    }
}
