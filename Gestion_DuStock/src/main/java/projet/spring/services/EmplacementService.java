package projet.spring.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import projet.spring.entities.Emplacement;

import projet.spring.repositories.EmplacementRepository;
@Service
public class EmplacementService {
	@Autowired
	EmplacementRepository emplacement;
	
	public Emplacement createEmplacement(Emplacement h) {
		return emplacement.save(h);
	}
	
	public Emplacement updateEmplacement(Emplacement h,Long id) {
		h.setId(id);
		emplacement.save(h);
		return h;
	}

	public boolean deleteEmplacement(long id) {
		emplacement.deleteById(id);
		return true;
	}
	
	public List<Emplacement> getAllEmplacement() {
		return  emplacement.findAll();
	}

}
