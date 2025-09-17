package iss4u.ehr.backoffice.parameterization.human_resources.repositories;

import iss4u.ehr.backoffice.parameterization.human_resources.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
