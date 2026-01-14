package raystech.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import raystech.demo.model.StudentInformation;

@Repository
public interface StudentInfoRepo extends JpaRepository<StudentInformation, Long> {

}
