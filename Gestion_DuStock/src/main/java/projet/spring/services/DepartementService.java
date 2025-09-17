package projet.spring.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import projet.spring.entities.Departement;
import projet.spring.repositories.DepartementRepository;


@Service
public class DepartementService {
	
	@Autowired
	DepartementRepository departement;
	
	public Departement createDepartement(Departement d) {
		return departement.save(d);
	}
	
	public Departement updateDepartement(Departement d ,Long id) {
		d.setId(id);
		departement.save(d);
		return d;
	}

	
	
	public boolean deleteDepartement(Long id) {
		departement.deleteById(id);
		return true;
	}
	
	public List<Departement> getAllDepartement() {
		return  departement.findAll();
	}

}
