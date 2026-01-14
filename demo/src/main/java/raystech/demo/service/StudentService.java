package raystech.demo.service;

import org.springframework.stereotype.Service;
import raystech.demo.model.StudentInformation;

import java.util.List;

@Service
public interface StudentService {

    StudentInformation addStudent(StudentInformation studentInformation);

    StudentInformation updateStudent(Long id, StudentInformation studentInformation);

    void deleteStudent(Long id);

    List<StudentInformation> listAllStudent ();

    StudentInformation getStudentById (Long id);
}
