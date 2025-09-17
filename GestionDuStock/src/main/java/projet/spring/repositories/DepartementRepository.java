package projet.spring.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import projet.spring.entities.Departement;

public interface DepartementRepository extends JpaRepository<Departement,Integer> {

}
