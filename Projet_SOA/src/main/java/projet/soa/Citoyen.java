package projet.soa;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="citoyen")
public class Citoyen {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	 private int code;
	 private String cinpere;
    private String nompere;
  private String prenom;
public int getCode() {
	return code;
}
public void setCode(int code) {
	this.code = code;
}
public String getCinpere() {
	return cinpere;
}
public void setCinpere(String cinpere) {
	this.cinpere = cinpere;
}
public String getNompere() {
	return nompere;
}
public void setNompere(String nompere) {
	this.nompere = nompere;
}
public String getPrenom() {
	return prenom;
}
public void setPrenom(String prenom) {
	this.prenom = prenom;
}
public Citoyen() {
	super();
}
	
  
  
}
	
	


