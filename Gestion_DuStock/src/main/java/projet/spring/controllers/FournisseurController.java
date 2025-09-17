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

import projet.spring.entities.Founisseur;
import projet.spring.services.FournisseurService;

@RestController
@CrossOrigin(origins=("*"))
@RequestMapping("fournisseurs")
public class FournisseurController {
	@Autowired
	private FournisseurService service;
	

	@PostMapping()
	public Founisseur createFournisseur(@RequestBody Founisseur fournisseur) {
		return service.createFournisseur(fournisseur);
	}
	
	
	@GetMapping() 
	  List<Founisseur> all(){ 
		  return service.getAllFounisseur(); 
	}
	
	 @PutMapping("/{id}")
	 Founisseur replaceFournisseur(@RequestBody Founisseur newFournisseur, @PathVariable Long id) {
		 newFournisseur.setId(id);
		  return service.updateUser(newFournisseur, id);
	 }
	
	@DeleteMapping("/{id}")
	  void deleteFournisseur(@PathVariable Long id) {
		  service.deleteFournisseur(id);
	  }

	public FournisseurController(FournisseurService service) {
		super();
		this.service = service;
	}
	@GetMapping("/{id}") 
    public Founisseur afficheFournisseur(@PathVariable long id){ 
         return service.getFounisseurbyid(id);
   }
	 

}
