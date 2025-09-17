package iss4u.ehr.backoffice.parameterization.medical_record.entities;

import lombok.*;

import javax.persistence.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Getter
@Setter
@Entity
@Table(name = "BioAnalyses")
public class BioAnalyses {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer analyse_Key;

    @Column(name = "AnalyseName", nullable = false)
    private String ansNm;

    @Column(name = "Unit_Mesure", nullable = false)
    private String unitMesure;

    @Column(name = "Min_ref", nullable = false)
    private String minRef;

    @Column(name = "Max_ref", nullable = false)
    private String maxRef;

    @Column(name = "BioAnalyse_type", nullable = false)
    private String bioAnsTyp;

    @Column(name = "BioAnalyse_description", nullable = false)
    private String bioAnsDesc;

    @Column(name="AnalyseRcrdSts", nullable=false)
    private Integer analyseRcrdSts ;

	public Integer getAnalyse_Key() {
		return analyse_Key;
	}

	public void setAnalyse_Key(Integer analyse_Key) {
		this.analyse_Key = analyse_Key;
	}

	public String getAnsNm() {
		return ansNm;
	}

	public void setAnsNm(String ansNm) {
		this.ansNm = ansNm;
	}

	public String getUnitMesure() {
		return unitMesure;
	}

	public void setUnitMesure(String unitMesure) {
		this.unitMesure = unitMesure;
	}

	public String getMinRef() {
		return minRef;
	}

	public void setMinRef(String minRef) {
		this.minRef = minRef;
	}

	public String getMaxRef() {
		return maxRef;
	}

	public void setMaxRef(String maxRef) {
		this.maxRef = maxRef;
	}

	public String getBioAnsTyp() {
		return bioAnsTyp;
	}

	public void setBioAnsTyp(String bioAnsTyp) {
		this.bioAnsTyp = bioAnsTyp;
	}

	public String getBioAnsDesc() {
		return bioAnsDesc;
	}

	public void setBioAnsDesc(String bioAnsDesc) {
		this.bioAnsDesc = bioAnsDesc;
	}

	public Integer getAnalyseRcrdSts() {
		return analyseRcrdSts;
	}

	public void setAnalyseRcrdSts(Integer analyseRcrdSts) {
		this.analyseRcrdSts = analyseRcrdSts;
	}

	

}


