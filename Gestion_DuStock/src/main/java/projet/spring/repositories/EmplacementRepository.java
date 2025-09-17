package projet.spring.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import projet.spring.entities.Emplacement;

public interface EmplacementRepository extends JpaRepository<Emplacement,Long> {

}
