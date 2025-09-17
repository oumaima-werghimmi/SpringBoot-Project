package projet.spring.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import projet.spring.entities.Materiel;
import projet.spring.services.MaterielService;


@RestController
@CrossOrigin(origins=("*"))
@RequestMapping("materiel")
public class MaterielController {
	
	@Autowired
	private MaterielService service;
	
	public MaterielController(MaterielService service) {
		this.service = service;
	}

	
	
	@PostMapping()
	public Materiel createMateriel(@RequestBody Materiel materiel) {
		return service.createMateriel(materiel);
	}
	
	@GetMapping() 
	  List<Materiel> all(){ 
		  return service.getAllMateriel(); 
	}
	
	 @PutMapping("/{id}")
	  Materiel replaceMateriel(@RequestBody Materiel newMateriel, @PathVariable Long id) {
		 newMateriel.setId(id);
		  return service.updateMateriel(newMateriel, id);
	 }
	
	@DeleteMapping("/{id}")
	  void deleteMateriel(@PathVariable int id) {
		  service.deleteMateriel(id);
	  }
	 
	


}
