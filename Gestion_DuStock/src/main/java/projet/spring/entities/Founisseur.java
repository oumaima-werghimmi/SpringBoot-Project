package projet.spring.entities;

import jakarta.persistence.Entity;

@Entity
public class Founisseur extends Personne {
	
	private  String adresse;
	private String telephone;
	
	public String getAdresse() {
		return adresse;
	}
	public void setAdresse(String adresse) {
		this.adresse = adresse;
	}
	public String getTelephone() {
		return telephone;
	}
	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}
	@Override
	public String toString() {
		return "Fournisseur [adresse=" + adresse + ", telephone=" + telephone + "]";
	}
	public Founisseur( String nom, String prenom, String adresse, String telephone) {
		super( nom, prenom);
		this.adresse = adresse;
		this.telephone = telephone;
	}
	public Founisseur() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Founisseur( String nom, String prenom) {
		super (nom, prenom);
		// TODO Auto-generated constructor stub
	}
	

}
