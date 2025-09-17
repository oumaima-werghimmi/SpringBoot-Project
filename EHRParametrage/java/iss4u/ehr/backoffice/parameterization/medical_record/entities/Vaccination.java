package iss4u.ehr.backoffice.parameterization.medical_record.entities;

import iss4u.ehr.backoffice.parameterization.medical_record.entities.SideEff;
import lombok.*;

import javax.persistence.*;



@AllArgsConstructor
@NoArgsConstructor
@Data
@Getter
@Setter
@Entity
@Table(name = "Vaccination")
public class Vaccination {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer vaccination_Key;
    @Column(name = "Vaccination_name", nullable = false)
    private String vacNm;
    @Column(name = "Vac_drug", nullable = false)
    private String vacDrg;
    @Column(name = "Manufacturer", nullable = false)
    private String mnf;
    @Column(name = "Side_Effects", nullable = false)
    private SideEff side_eff;
    @Column(name = "Vaccination_type", nullable = false)
    private String vacTyp;
    @Column(name = "Target_disease", nullable = false)
    private String targetDis;
    @Column(name="Vaccination_RcrdSts", nullable=false)
    private Integer vaccinationRcrdSts ;
	public Integer getVaccination_Key() {
		return vaccination_Key;
	}
	public void setVaccination_Key(Integer vaccination_Key) {
		this.vaccination_Key = vaccination_Key;
	}
	public String getVacNm() {
		return vacNm;
	}
	public void setVacNm(String vacNm) {
		this.vacNm = vacNm;
	}
	public String getVacDrg() {
		return vacDrg;
	}
	public void setVacDrg(String vacDrg) {
		this.vacDrg = vacDrg;
	}
	public String getMnf() {
		return mnf;
	}
	public void setMnf(String mnf) {
		this.mnf = mnf;
	}
	public SideEff getSide_eff() {
		return side_eff;
	}
	public void setSide_eff(SideEff side_eff) {
		this.side_eff = side_eff;
	}
	public String getVacTyp() {
		return vacTyp;
	}
	public void setVacTyp(String vacTyp) {
		this.vacTyp = vacTyp;
	}
	public String getTargetDis() {
		return targetDis;
	}
	public void setTargetDis(String targetDis) {
		this.targetDis = targetDis;
	}
	public Integer getVaccinationRcrdSts() {
		return vaccinationRcrdSts;
	}
	public void setVaccinationRcrdSts(Integer vaccinationRcrdSts) {
		this.vaccinationRcrdSts = vaccinationRcrdSts;
	}
    
    
	

}

