package projet.spring.repositories;

import jakarta.transaction.Transactional;
import projet.spring.entities.Founisseur;
@Transactional
public interface FournisseurRepository extends PersonneRepository<Founisseur>{

}
