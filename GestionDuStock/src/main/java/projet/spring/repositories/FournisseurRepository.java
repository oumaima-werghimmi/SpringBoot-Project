package projet.spring.repositories;

import jakarta.transaction.Transactional;
import projet.spring.entities.Fournisseur;
@Transactional
public interface FournisseurRepository extends PersonneRepository<Fournisseur> {

}
