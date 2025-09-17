package rev.rest;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;



public interface MedicamentRepository extends JpaRepository<Medicament, Long> {
    @Query("SELECT m FROM Medicament m WHERE m.nomMedicament = :nomMedicament")
    List<Medicament> findByNom(@Param("nomMedicament") String nomMedicament);
}


