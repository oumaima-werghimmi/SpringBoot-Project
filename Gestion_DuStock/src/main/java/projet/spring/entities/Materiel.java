
package projet.spring.entities;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;



@Entity
//@Data
//@AllArgsConstructor
//@NoArgsConstructors
//@JsonIgnoreProperties(value= {"handler","hibernateLazyInitializer","FieldHandler"})
public class Materiel  implements Serializable {
	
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
	  @ManyToMany
	   @JoinTable(name = "materiel_user")
	    private List<User> users;
	 
	  @ManyToMany
	   @JoinTable(name = "materiel_Fournisseur")
	    private List<Founisseur> fournisseur;
	  
	  
	  
	  
	  @OneToOne()
		@JoinColumn(name=" idEmplacement ")
		private Emplacement emplacement;
	  
	  public List<User> getUsers() {
		return users;
	}
	public void setUsers(List<User> users) {
		this.users = users;
	}
	public List<Founisseur> getFournisseur() {
		return fournisseur;
	}
	public void setFournisseur(List<Founisseur> fournisseur) {
		this.fournisseur = fournisseur;
	}

	public Emplacement getEmplacement() {
		return emplacement;
	}
	public void setEmplacement(Emplacement emplacement) {
		this.emplacement = emplacement;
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
