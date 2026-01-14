package raystech.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import raystech.demo.model.ParentInformation;

@Repository
public interface ParentInfoRepo extends JpaRepository<ParentInformation, Long> {

}
