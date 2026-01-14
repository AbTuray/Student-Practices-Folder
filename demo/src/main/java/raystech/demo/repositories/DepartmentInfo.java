package raystech.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import raystech.demo.model.Department;

@Repository
public interface DepartmentInfo extends JpaRepository<Department, Long> {

}
