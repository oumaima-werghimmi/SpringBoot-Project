package projet.spring.repositories;



import jakarta.transaction.Transactional;
import projet.spring.entities.User;

@Transactional
public interface UserRepository extends PersonneRepository<User>{

}
