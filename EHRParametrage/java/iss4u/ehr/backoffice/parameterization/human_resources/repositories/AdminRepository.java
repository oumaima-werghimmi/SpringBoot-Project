package iss4u.ehr.backoffice.parameterization.human_resources.repositories;

import iss4u.ehr.backoffice.parameterization.human_resources.entities.Administrator;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<Administrator, Long> {
}
