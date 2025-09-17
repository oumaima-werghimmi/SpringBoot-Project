package projet.soa;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CitoyenRepository extends JpaRepository <Citoyen , Long>{
	Citoyen save(Citoyen citoyen);

}
