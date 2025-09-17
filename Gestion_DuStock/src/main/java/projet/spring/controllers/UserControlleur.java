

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

import projet.spring.entities.User;
import projet.spring.services.UserService;

@RestController
@CrossOrigin(origins=("*"))
@RequestMapping("users")
public class UserControlleur {
	@Autowired
	private UserService service;

	@PostMapping()
	public User createUser(@RequestBody User user) {
		return service.createUser(user);
	}
	
	@GetMapping() 
	  List<User> all(){ 
		  return service.getAllUser(); 
	}
	
	 @PutMapping("/{id}")
	  User replaceUser(@RequestBody User newUser, @PathVariable Long id) {
		 newUser.setId(id);
		  return service.updateUser(newUser, id);
	 }
	
	@DeleteMapping("/{id}")
	  void deleteUser(@PathVariable Long id) {
		  service.deleteUser(id);
	  }
	 
	


}
