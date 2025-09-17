package projet.spring.entities;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Emplacement implements Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id ;
	private String adresse;
	
	
	@OneToOne(mappedBy="emplacement")
	private  Materiel materiel;
	
	public Materiel getMateriel() {
		return materiel;
	}
	public void setMateriel(Materiel materiel) {
		this.materiel = materiel;
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getAdresse() {
		return adresse;
	}
	public void setAdresse(String adresse) {
		this.adresse = adresse;
	}
	@Override
	public String toString() {
		return "Emplacement [id=" + id + ", adresse=" + adresse + "]";
	}
	public Emplacement( String adresse) {
		super();
		
		this.adresse = adresse;
	}
	public Emplacement() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Emplacement( String adresse, Materiel materiel) {
		super();

		this.adresse = adresse;
		this.materiel = materiel;
	}
	
}
