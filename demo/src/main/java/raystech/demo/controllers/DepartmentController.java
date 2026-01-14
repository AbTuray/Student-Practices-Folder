package raystech.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import raystech.demo.model.Department;
import raystech.demo.service.DepartmentManager;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/departments/api")
public class DepartmentController {

    @Autowired
    private DepartmentManager departmentManager;

    @RequestMapping(value = "/list/departments", method = RequestMethod.GET)
    public ResponseEntity<List<Department>> getAllDepartment(){
        try{
            return ResponseEntity.ok(departmentManager.listAllDepartments());
        } catch (Exception e) {
            throw  new RuntimeException("Failed to retrieve department: " + e.getMessage());
        }
    }
}
