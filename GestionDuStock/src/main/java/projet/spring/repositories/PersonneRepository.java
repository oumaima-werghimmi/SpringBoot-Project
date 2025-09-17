package projet.spring.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import projet.spring.entities.Personne;

@NoRepositoryBean
public interface PersonneRepository <T extends Personne >extends JpaRepository<T,Integer> {

}