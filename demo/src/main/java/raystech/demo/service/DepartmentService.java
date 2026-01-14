package raystech.demo.service;

import org.springframework.stereotype.Service;
import raystech.demo.model.Department;

import java.util.List;

@Service
public interface DepartmentService {

    Department addDepartment(Department department);

    Department updateDepartment(Long id, Department department);

    void deleteDepartment(Long id);

    Department getDepartmentById (Long id);

    List<Department> listAllDepartments ();
}
