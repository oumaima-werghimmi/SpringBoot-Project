package projet.spring.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
/*
@Data
@AllArgsConstructor
//@NoArgsConstructors
@JsonIgnoreProperties(value= {"handler","hibernateLazyInitializer","FieldHandler"})*/
public class User extends Personne {
	
	  @ManyToOne
	 @JoinColumn(name = "departement_id")
	    private Departement departement;
	

	public Departement getDepartement() {
		return departement;
	}

	public void setDepartement(Departement departement) {
		this.departement = departement;
	}
	@Override
	public String toString() {
		return "User [departement=" + departement + "]";
	}


	public User(String nom, String prenom) {
		super( nom, prenom);
		
	}

	public User() {
		super();
		// TODO Auto-generated constructor stub
	}

	public User(String nom, String prenom, Departement departement) {
		super(nom, prenom);
		this.departement = departement;
	}

	


	
	


}
