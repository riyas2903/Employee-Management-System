package com.example.department_service.service;

import com.example.department_service.entity.Department;
import com.example.department_service.exception.DepartmentNotFoundException;
import com.example.department_service.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    public Department addDepartment(Department department){
        return departmentRepository.save(department);
    }

    public List<Department> getAllDepartments(){
        return departmentRepository.findAll();
    }

    public Department getDepartmentById(Long id){
        return departmentRepository.findById(id).orElseThrow(()-> new DepartmentNotFoundException("Department not found with id: " + id));
    }

    public Department updateDepartment(Long id, Department department){
        Department dpt = departmentRepository.findById(id).orElseThrow(()-> new DepartmentNotFoundException("Department not found with id: " + id));
        dpt.setDepartmentCode(department.getDepartmentCode());
        dpt.setName(department.getName());
        dpt.setLocation(department.getLocation());
        dpt.setManagerName(department.getManagerName());
        dpt.setId(department.getId());
        return departmentRepository.save(dpt);
    }

    public Department patchDepartment(Long id, Department department){
        Department dpt = departmentRepository.findById(id).orElseThrow(()-> new DepartmentNotFoundException("Department not found with id: " + id));
        if(department.getDepartmentCode() != null){
            dpt.setDepartmentCode(department.getDepartmentCode());
        }
        if(department.getName() != null){
            dpt.setName(department.getName());
        }
        if(department.getLocation() != null){
            dpt.setLocation(department.getLocation());
        }
        if(department.getManagerName() != null){
            dpt.setManagerName(department.getManagerName());
        }
        return departmentRepository.save(dpt);
    }

    public void deleteDepartment(Long id){
        Department dpt = departmentRepository.findById(id).orElseThrow(()-> new DepartmentNotFoundException("Department not found with id: " + id));
        departmentRepository.delete(dpt);
    }
}
