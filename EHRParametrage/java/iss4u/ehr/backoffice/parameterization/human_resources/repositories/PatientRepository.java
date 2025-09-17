
package iss4u.ehr.backoffice.parameterization.human_resources.repositories;
import iss4u.ehr.backoffice.parameterization.human_resources.entities.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
}
