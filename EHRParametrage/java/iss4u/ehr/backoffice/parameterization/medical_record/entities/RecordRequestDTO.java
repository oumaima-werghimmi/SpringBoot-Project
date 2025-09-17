package iss4u.ehr.backoffice.parameterization.medical_record.entities;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class RecordRequestDTO {
    private Integer patientId;
    private Date creationDateTime;
    private String auditTrail;
    private Integer id_DMP;
	public Integer getPatientId() {
		return patientId;
	}
	public void setPatientId(Integer patientId) {
		this.patientId = patientId;
	}
	public Date getCreationDateTime() {
		return creationDateTime;
	}
	public void setCreationDateTime(Date creationDateTime) {
		this.creationDateTime = creationDateTime;
	}
	public String getAuditTrail() {
		return auditTrail;
	}
	public void setAuditTrail(String auditTrail) {
		this.auditTrail = auditTrail;
	}
	public Integer getId_DMP() {
		return id_DMP;
	}
	public void setId_DMP(Integer id_DMP) {
		this.id_DMP = id_DMP;
	}
    
	

}
