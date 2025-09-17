package projet.spring.entities;



import java.io.Serializable;

import org.springframework.data.annotation.Id;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;


@Entity
public class Etudiant implements Serializable {
	
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	private long id;
	private String nom;
	private String prenom;
	private String mail;
	private String mdp;
	private String pieceJoint ;
	private String specialite;
	private String message ;
	
	public Etudiant(long id, String nom, String prenom, String mail, String mdp, String pieceJoint, String specialite,
			String message) {
		super();
		this.id = id;
		this.nom = nom;
		this.prenom = prenom;
		this.mail = mail;
		this.mdp = mdp;
		this.pieceJoint = pieceJoint;
		this.specialite = specialite;
		this.message = message;
	}
	public String getPieceJoint() {
		return pieceJoint;
	}
	public void setPieceJoint(String pieceJoint) {
		this.pieceJoint = pieceJoint;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getMdp() {
		return mdp;
	}
	public void setMdp(String mdp) {
		this.mdp = mdp;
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
	public String getPrenom() {
		return prenom;
	}
	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}
	public String getMail() {
		return mail;
	}
	public void setMail(String mail) {
		this.mail = mail;
	}
	public String getSpecialite() {
		return specialite;
	}
	public void setSpecialite(String specialite) {
		this.specialite = specialite;
	}

	public Etudiant() {
		super();
	}
}
