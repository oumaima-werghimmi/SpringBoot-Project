package ma.enset.inventoryService;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import ma.enset.inventoryService.entities.Product;
import ma.enset.inventoryService.repositories.ProductRepository;

@SpringBootApplication
public class InventoryServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventoryServiceApplication.class, args);
	}
	 @Bean
	    CommandLineRunner start(ProductRepository productRepository) {
	        return args -> {
	            productRepository.deleteAll(); // pour éviter les doublons à chaque démarrage
	            productRepository.save(new Product(null, "Ordinateur HP", 7500, 12));
	            productRepository.save(new Product(null, "Imprimante Epson", 1200, 4));
	            productRepository.save(new Product(null, "Scanner Canon", 600, 3));
	            System.out.println("Produits insérés dans MongoDB ✔");
	        };
	    }
}
