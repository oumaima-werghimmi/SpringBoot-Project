package projet.spring.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import projet.spring.entities.User;
import projet.spring.repositories.UserRepository;
@Service
public class UserService {
	
	@Autowired
	 UserRepository user;
	
	public User createUser(User u) {
		return user.save(u);
	}
	
	public User updateUser(User u,Long id) {
		u.setId(id);
		user.save(u);
		return u;
	}

	
	
	public boolean deleteUser(Long id) {
		user.deleteById(id);
		return true;
	}
	
	public List<User> getAllUser() {
		return  user.findAll();
	}

}
