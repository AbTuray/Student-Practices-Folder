package raystech.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import raystech.demo.model.Department;
import raystech.demo.repositories.DepartmentInfo;

import java.util.List;

@Service
public class DepartmentManager implements DepartmentService{

    @Autowired
    private DepartmentInfo departmentRepo;

    @Override
    public Department addDepartment(Department department) {
        return departmentRepo.save(department);
    }

    @Override
    public Department updateDepartment(Long id, Department department) {
        Department dept = departmentRepo.findById(id).orElseThrow(()-> new RuntimeException("Department not found"));
        dept.setName(department.getName());
        dept.setStatus(department.getStatus());
        return null;
    }

    @Override
    public void deleteDepartment(Long id) {
        departmentRepo.deleteById(id);
    }

    @Override
    public Department getDepartmentById(Long id) {
        return departmentRepo.findById(id).orElseThrow(()-> new RuntimeException("Department not found"));
    }

    @Override
    public List<Department> listAllDepartments() {
        return departmentRepo.findAll();
    }
}
