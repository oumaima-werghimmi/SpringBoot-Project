package projet.spring.entities;

import java.io.Serializable;

import jakarta.persistence.Entity;
@Entity
public class User extends Personne{
	private  Departement departement;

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

	public User(long id, String nom, String prenom, Departement departement) {
		super(id, nom, prenom);
		this.departement = departement;
	}

	public User() {
		super();
		// TODO Auto-generated constructor stub
	}

	public User(long id, String nom, String prenom) {
		super(id, nom, prenom);
		// TODO Auto-generated constructor stub
	}
	
	
	

}
