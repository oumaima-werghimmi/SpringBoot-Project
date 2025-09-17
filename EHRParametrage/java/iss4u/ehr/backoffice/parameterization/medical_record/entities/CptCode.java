package iss4u.ehr.backoffice.parameterization.medical_record.entities;

import lombok.*;

import javax.persistence.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Getter
@Setter
@Entity
@Table(name = "CptCodes")

public class CptCode {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer surgical_Key;

    @Column(name = "Text", nullable = false)
    private String txt;

    @Column(name = "Phase", nullable = false)
    private String phase;

    @Column(name = "Sector_Tarif", nullable = false)
    private String secTarif;

    @Column(name = "NonSector_Tarif", nullable = false)
    private String nnSecTarif;

    @Column(name = "prior_agreement", nullable = false)
    private String priorAgreement;

    @Column(name = "Exo_TM", nullable = false)
    private String exoTM;

    @Column(name="Rembt_ss_Cditions", nullable=false)
    private String rembt_ss_Cditions ;

    @Column(name="grouping", nullable=false)
    private String grouping ;

    @Column(name="CptCodeRcrdSts", nullable=false)
    private Integer CptCodeRcrdSts ;

	public Integer getSurgical_Key() {
		return surgical_Key;
	}

	public void setSurgical_Key(Integer surgical_Key) {
		this.surgical_Key = surgical_Key;
	}

	public String getTxt() {
		return txt;
	}

	public void setTxt(String txt) {
		this.txt = txt;
	}

	public String getPhase() {
		return phase;
	}

	public void setPhase(String phase) {
		this.phase = phase;
	}

	public String getSecTarif() {
		return secTarif;
	}

	public void setSecTarif(String secTarif) {
		this.secTarif = secTarif;
	}

	public String getNnSecTarif() {
		return nnSecTarif;
	}

	public void setNnSecTarif(String nnSecTarif) {
		this.nnSecTarif = nnSecTarif;
	}

	public String getPriorAgreement() {
		return priorAgreement;
	}

	public void setPriorAgreement(String priorAgreement) {
		this.priorAgreement = priorAgreement;
	}

	public String getExoTM() {
		return exoTM;
	}

	public void setExoTM(String exoTM) {
		this.exoTM = exoTM;
	}

	public String getRembt_ss_Cditions() {
		return rembt_ss_Cditions;
	}

	public void setRembt_ss_Cditions(String rembt_ss_Cditions) {
		this.rembt_ss_Cditions = rembt_ss_Cditions;
	}

	public String getGrouping() {
		return grouping;
	}

	public void setGrouping(String grouping) {
		this.grouping = grouping;
	}

	public Integer getCptCodeRcrdSts() {
		return CptCodeRcrdSts;
	}

	public void setCptCodeRcrdSts(Integer cptCodeRcrdSts) {
		CptCodeRcrdSts = cptCodeRcrdSts;
	}



}


