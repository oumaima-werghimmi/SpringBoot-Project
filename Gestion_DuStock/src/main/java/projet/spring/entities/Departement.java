package projet.spring.entities;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
@Entity

public class Departement  implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
    private long id ;
	private String nom;
	private String etage ;
	
	@OneToMany 
	private List<User>users;
	
	
	public List<User> getUsers() {
		return users;
	}
	public void setUsers(List<User> users) {
		this.users = users;
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getEtage() {
		return etage;
	}
	public void setEtage(String etage) {
		this.etage = etage;
	}
	public Departement( String nom, String etage) {
		super();
	
		this.nom = nom;
		this.etage = etage;
	}
	public Departement() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Departement [id=" + id + ", nom=" + nom + ", etage=" + etage + "]";
	}
	public Departement(long id, String nom, String etage, List<User> users) {
		super();
		this.id = id;
		this.nom = nom;
		this.etage = etage;
		this.users = users;
	}

}
