package projet.spring.entities;

public class Fournisseur extends Personne {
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
	public Fournisseur(long id, String nom, String prenom, String adresse, String telephone) {
		super(id, nom, prenom);
		this.adresse = adresse;
		this.telephone = telephone;
	}
	public Fournisseur() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Fournisseur(long id, String nom, String prenom) {
		super(id, nom, prenom);
		// TODO Auto-generated constructor stub
	}
	
	

}
