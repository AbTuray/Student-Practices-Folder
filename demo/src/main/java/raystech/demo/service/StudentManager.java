package raystech.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import raystech.demo.model.StudentInformation;
import raystech.demo.repositories.StudentInfoRepo;

import java.util.List;

@Service
public class StudentManager implements StudentService{

    @Autowired
    private StudentInfoRepo studentInfoRepo;

    @Override
    public StudentInformation addStudent(StudentInformation studentInformation) {
        return studentInfoRepo.save(studentInformation);
    }

    @Override
    public StudentInformation updateStudent(Long id, StudentInformation studentInformation) {
        StudentInformation student = studentInfoRepo.findById(id).orElseThrow(()-> new RuntimeException("Student not found"));
        // Update Name fields
        student.setFirstName(studentInformation.getFirstName());
        student.setLastName(studentInformation.getLastName());
        // Update Email field
        student.setEmail(studentInformation.getEmail());
        // Update Age field
        student.setAge(studentInformation.getAge());
        // Update Department field
        student.setDepartment(studentInformation.getDepartment());
        // Update Created at
        student.setCreatedAt(studentInformation.getCreatedAt());
        // Update Gender field
        student.setGender(studentInformation.getGender());
        // Update other fields
        student.setAddress(studentInformation.getAddress());
        student.setParent(studentInformation.getParent());
        student.setPhoneNumber(studentInformation.getPhoneNumber());
        return studentInfoRepo.save(student);
    }

    @Override
    public void deleteStudent(Long id) {
        studentInfoRepo.deleteById(id);
    }

    @Override
    public List<StudentInformation> listAllStudent() {
        return studentInfoRepo.findAll();
    }

    @Override
    public StudentInformation getStudentById(Long id) {
        return studentInfoRepo.findById(id).orElseThrow(()-> new RuntimeException("Student not found"));
    }
}
