package projet.spring.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import projet.spring.entities.Materiel;
import projet.spring.repositories.MaterielRepository;

@Service

public class MaterielService {
	@Autowired
	 MaterielRepository matriel;
	
	public Materiel createMateriel(Materiel h) {
		return matriel.save(h);
	}
	
	public Materiel updateMateriel(Materiel h,Long id) {
		h.setId(id);
		matriel.save(h);
		return h;
	}

	
	
	public boolean deleteMateriel(int id) {
		matriel.deleteById(id);
		return true;
	}
	
	public List<Materiel> getAllMateriel() {
		return  matriel.findAll();
	}

}
