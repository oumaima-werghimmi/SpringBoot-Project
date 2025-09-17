package ma.enset.inventoryService.repositories;



import org.springframework.data.mongodb.repository.MongoRepository;
import ma.enset.inventoryService.entities.Product;

public interface ProductRepository extends MongoRepository<Product, String> {
    // méthodes CRUD prêtes à l'emploi
}
