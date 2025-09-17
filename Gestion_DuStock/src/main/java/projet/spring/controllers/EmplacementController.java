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


import projet.spring.entities.Emplacement;
import projet.spring.services.EmplacementService;

@RestController
@CrossOrigin(origins=("*"))
@RequestMapping("emplacements")
public class EmplacementController {
	@Autowired
	private EmplacementService service;

	@PostMapping("create")
	public Emplacement createEmplacement(@RequestBody Emplacement emplacement) {
		return service.createEmplacement(emplacement);
	}
	
	@GetMapping() 
	  List<Emplacement> all(){ 
		  return service.getAllEmplacement(); 
	}
	
	 @PutMapping("modifie/{id}")
	 Emplacement replaceEmplacement(@RequestBody Emplacement newEmplacement, @PathVariable Long id) {
		 newEmplacement.setId(id);
		  return service.updateEmplacement(newEmplacement, id);
	 }
	
	@DeleteMapping("delete/{id}")
	  void deleteEmplacement(@PathVariable Long id) {
		  service.deleteEmplacement(id);
	  }
	 
	


}
