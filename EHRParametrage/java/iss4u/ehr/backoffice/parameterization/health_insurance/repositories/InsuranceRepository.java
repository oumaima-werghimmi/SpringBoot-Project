package iss4u.ehr.backoffice.parameterization.health_insurance.repositories;

import iss4u.ehr.backoffice.parameterization.health_insurance.entities.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
    List<Insurance> findByInsNm(String insNm);
}









