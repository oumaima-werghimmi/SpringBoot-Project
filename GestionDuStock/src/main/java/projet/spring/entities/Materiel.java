package projet.spring.entities;

import java.io.Serializable;
import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

 @Entity
 @Table(name="TableMatriel")
public class Materiel implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id ;
	private String nom;
	private String numSerie;
	private String description;
	private LocalDate dateAchat;
	private LocalDate dateExperation ;
	private String etat;
	
	
	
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
	public String getNumSerie() {
		return numSerie;
	}
	public void setNumSerie(String numSerie) {
		this.numSerie = numSerie;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public LocalDate getDateAchat() {
		return dateAchat;
	}
	public void setDateAchat(LocalDate dateAchat) {
		this.dateAchat = dateAchat;
	}
	public LocalDate getDateExperation() {
		return dateExperation;
	}
	public void setDateExperation(LocalDate dateExperation) {
		this.dateExperation = dateExperation;
	}
	public String getEtat() {
		return etat;
	}
	public void setEtat(String etat) {
		this.etat = etat;
	}
	public Materiel( String nom, String numSerie, String description, LocalDate dateAchat,
			LocalDate dateExperation, String etat) {
		super();
		
		this.nom = nom;
		this.numSerie = numSerie;
		this.description = description;
		this.dateAchat = dateAchat;
		this.dateExperation = dateExperation;
		this.etat = etat;
	}
	public Materiel() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Materiel [id=" + id + ", nom=" + nom + ", numSerie=" + numSerie + ", description=" + description
				+ ", dateAchat=" + dateAchat + ", dateExperation=" + dateExperation + ", etat=" + etat + "]";
	}
	
	

}
