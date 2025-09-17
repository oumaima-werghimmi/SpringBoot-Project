package projet.spring.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import projet.spring.entities.Founisseur;
import projet.spring.repositories.FournisseurRepository;
@Service
public class FournisseurService {
	
	@Autowired
	FournisseurRepository fournisseur;
	
	public Founisseur createFournisseur(Founisseur u) {
		return fournisseur.save(u);
	}
	
	public Founisseur updateUser(Founisseur u,Long id) {
		u.setId(id);
		fournisseur.save(u);
		return u;
	}
	public Founisseur getFounisseurbyid(long id){
        Optional<Founisseur> h=fournisseur.findById( id);
            return h.get();
    }

	
	
	public boolean deleteFournisseur(Long id) {
		fournisseur.deleteById(id);
		return true;
	}
	
	public List<Founisseur> getAllFounisseur() {
		return  fournisseur.findAll();
	}

}
