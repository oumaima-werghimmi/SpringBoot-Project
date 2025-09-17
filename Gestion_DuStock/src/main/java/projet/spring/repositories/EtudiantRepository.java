package projet.spring.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import projet.spring.entities.Etudiant;

public interface EtudiantRepository extends JpaRepository<Etudiant, Integer>{

}
