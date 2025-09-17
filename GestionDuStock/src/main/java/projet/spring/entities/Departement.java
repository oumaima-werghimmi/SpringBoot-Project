package projet.spring.entities;

import java.io.Serializable;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class Departement implements Serializable  {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id ;
	private String nom;
	private String etage ;
	
	
	
	public Departement() {
		super();
		// TODO Auto-generated constructor stub
	}



	public Departement(long id, String nom, String etage) {
		super();
		this.id = id;
		this.nom = nom;
		this.etage = etage;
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



	@Override
	public String toString() {
		return "Departement [id=" + id + ", nom=" + nom + ", etage=" + etage + "]";
	}
	
	

}
