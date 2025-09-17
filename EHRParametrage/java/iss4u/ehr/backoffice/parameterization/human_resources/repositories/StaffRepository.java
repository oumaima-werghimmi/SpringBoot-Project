package iss4u.ehr.backoffice.parameterization.human_resources.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import iss4u.ehr.backoffice.parameterization.human_resources.entities.Staff.Staff;

import java.util.List;

@Repository

public interface StaffRepository extends JpaRepository<Staff, Long> {
    List<Staff> findByFirstName(String firstName);
}
