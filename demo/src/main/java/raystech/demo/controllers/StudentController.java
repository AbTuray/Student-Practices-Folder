package raystech.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import raystech.demo.model.StudentInformation;
import raystech.demo.service.StudentManager;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/students/api")
public class StudentController {

    @Autowired
    private StudentManager studentManager;

    @RequestMapping(value = "/add/student", method = RequestMethod.POST)
    public ResponseEntity<StudentInformation> addStudent(@RequestBody StudentInformation newStudent) {
        try{
            return ResponseEntity.ok(studentManager.addStudent(newStudent));
        } catch (Exception e) {
            throw  new RuntimeException("Failed to add student: " + e.getMessage());
        }
    }

    @RequestMapping(value = "/update/student/{id}", method = RequestMethod.PUT)
    public ResponseEntity<StudentInformation> updateStudent(@PathVariable Long id,@RequestBody StudentInformation updatedDetails) {
        try{
            StudentInformation updatedStudent = studentManager.updateStudent(id, updatedDetails);
            return ResponseEntity.ok(updatedStudent);
        } catch (Exception e) {
            throw  new RuntimeException("Failed to update student: " + e.getMessage());
        }
    }

    @RequestMapping(value = "/delete/student/{id}", method = RequestMethod.DELETE)
    public ResponseEntity<?> deleteStudent(@PathVariable Long id) {
        try{
            studentManager.deleteStudent(id);
            return ResponseEntity.ok("Student deleted successfully");
        } catch (Exception e) {
            throw  new RuntimeException("Failed to delete student: " + e.getMessage());
        }
    }

    @RequestMapping(value = "/list/students", method = RequestMethod.GET)
    public ResponseEntity<List<StudentInformation>> listAllStudents() {
        try{
            return ResponseEntity.ok(studentManager.listAllStudent());
        } catch (Exception e) {
            throw  new RuntimeException("Failed to retrieve students: " + e.getMessage());
        }
    }

    @RequestMapping(value = "/get/student/{id}", method = RequestMethod.GET)
    public ResponseEntity<StudentInformation> getStudentById(@PathVariable Long id) {
        try{
            StudentInformation student = studentManager.getStudentById(id);
            return ResponseEntity.ok(student);
        } catch (Exception e) {
            throw  new RuntimeException("Failed to retrieve student: " + e.getMessage());
        }
    }
}
