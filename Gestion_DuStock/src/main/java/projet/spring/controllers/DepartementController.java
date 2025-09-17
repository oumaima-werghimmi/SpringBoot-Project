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

import projet.spring.entities.Departement;
import projet.spring.services.DepartementService;

@RestController
@CrossOrigin(origins=("*"))

@RequestMapping("departements")
public class DepartementController {

	@Autowired
	private DepartementService service;

	@PostMapping()
	public Departement createDepartement(@RequestBody Departement departement) {
		return service.createDepartement(departement);
	}
	
	@GetMapping() 
 List<Departement> all(){ 
		  return service.getAllDepartement(); 
	}
	
	 @PutMapping("/{id}")
	  Departement replaceDepartement(@RequestBody Departement newDepartement, @PathVariable Long id) {
		 newDepartement.setId(id);
		  return service.updateDepartement(newDepartement, id);
	 }
	
	@DeleteMapping("/{id}")
	  void deleteDepartement(@PathVariable Long id) {
		  service.deleteDepartement(id);
	  }

	public DepartementController(DepartementService service) {
		super();
		this.service = service;
	}
	 

}
