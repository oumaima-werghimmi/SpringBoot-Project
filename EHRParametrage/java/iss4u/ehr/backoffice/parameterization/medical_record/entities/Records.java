package iss4u.ehr.backoffice.parameterization.medical_record.entities;

import iss4u.ehr.backoffice.parameterization.human_resources.entities.Patient;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Data
@Getter
@Setter
@Table(name = "records")
public class Records {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer dmpUniqueId;
    @OneToOne
    @JoinColumn(name = "patient_id") // Name of the foreign key column in the record table
    private Patient patient;

    private Date creationDateTime;
    private String witness_name;

    @Lob // Use @Lob for storing large text data
    private String auditTrail;

    public void setPatientId(Integer patientId) {
    }

	public Integer getDmpUniqueId() {
		return dmpUniqueId;
	}

	public void setDmpUniqueId(Integer dmpUniqueId) {
		this.dmpUniqueId = dmpUniqueId;
	}

	public Patient getPatient() {
		return patient;
	}

	public void setPatient(Patient patient) {
		this.patient = patient;
	}

	public Date getCreationDateTime() {
		return creationDateTime;
	}

	public void setCreationDateTime(Date creationDateTime) {
		this.creationDateTime = creationDateTime;
	}

	public String getWitness_name() {
		return witness_name;
	}

	public void setWitness_name(String witness_name) {
		this.witness_name = witness_name;
	}

	public String getAuditTrail() {
		return auditTrail;
	}

	public void setAuditTrail(String auditTrail) {
		this.auditTrail = auditTrail;
	}


}
