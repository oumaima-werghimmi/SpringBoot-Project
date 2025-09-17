package projet.spring;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import projet.spring.entities.Departement;
import projet.spring.entities.Emplacement;
import projet.spring.entities.Founisseur;
import projet.spring.entities.Materiel;
import projet.spring.entities.User;
import projet.spring.services.DepartementService;
import projet.spring.services.EmplacementService;
import projet.spring.services.FournisseurService;
import projet.spring.services.MaterielService;
import projet.spring.services.UserService;

@SpringBootApplication

public class GestionDuStockApplication implements CommandLineRunner {
	@Autowired
	private MaterielService materielService;
	@Autowired
	private UserService userService;
	@Autowired
	private DepartementService departementService;
	@Autowired
	private FournisseurService fournisseurService;
	@Autowired
	private EmplacementService emplacementService;

	@Bean
	public WebMvcConfigurer corsConfigurer() {
		return new WebMvcConfigurer() {
			@Override
			public void addCorsMappings(CorsRegistry registry) {
				registry.addMapping("/**").allowedOrigins("http://localhost:4200")
						.allowedMethods("GET", "POST", "PUT", "DELETE").allowedHeaders("*");
			}
		};
	}

	public static void main(String[] args) {
		SpringApplication.run(GestionDuStockApplication.class, args);

		System.out.print("heeeellllloooooo");
	}

	public void run(String... args) throws Exception {

		/*
		 * Materiel e1=new Materiel("oumayma","dffdss","147",LocalDate.of(2002, 10,
		 * 25),LocalDate.of(2002, 10, 25),"hggf"); Materiel e2=new
		 * Materiel("sarra","dffdss","1788",LocalDate.of(2002, 12,
		 * 14),LocalDate.of(2022, 10, 8),"hggf");
		 *//**
			 * User u1=new User("hichem","werghimmi",new Departement("info","4eme"));
			 *//*
				 * User u2=new User("bassma","bachir"); Departement d= new
				 * Departement("info","4eme");
				 * 
				 * departementService.createDepartement(d); u2.setDepartement(d);
				 * userService.createUser(u2); System.out.println(userService.getAllUser());
				 * 
				 * List<User> myList = new ArrayList<>(); myList.add(u2);
				 * 
				 * e1.setUsers(myList); materielService.createMateriel(e1);
				 * 
				 * Departement d1= new Departement("resource humaine","2eme");
				 * departementService.createDepartement(d);
				 * 
				 * materielService.createMateriel(e2);
				 * System.out.println(materielService.getAllMateriel());
				 * 
				 * // userService.createUser(u3);
				 * 
				 * 
				 * Founisseur f=new Founisseur("ali","hamemi","sousse","20154895");
				 * fournisseurService.createFournisseur(f);
				 * 
				 * System.out.println(fournisseurService.getAllFounisseur());
				 * 
				 * Emplacement e=new Emplacement("binzart");
				 * emplacementService.createEmplacement(e); e2.setEmplacement(e);
				 * System.out.println(emplacementService.getAllEmplacement());
				 */

	}

}
