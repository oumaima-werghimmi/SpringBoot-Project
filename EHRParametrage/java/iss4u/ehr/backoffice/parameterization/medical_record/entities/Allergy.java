package iss4u.ehr.backoffice.parameterization.medical_record.entities;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;


@AllArgsConstructor
@NoArgsConstructor
@Data
@Getter
@Setter
@Entity
@Table(name = "Allergy")
public class Allergy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer allergy_Key;

    @Column(name = "AllergyName", nullable = false)
    private String algNm;

    @Column(name = "AllergyGravity", nullable = false)
    private String algGrv;

    @Column(name = "AllergyDescription", nullable = false)
    private String algDesc;

    @Column(name = "AllergyType", nullable = false)
    private String algTyp;

    @Column(name="AllergyRcrdSts", nullable=false)
    private Integer allergyRcrdSts ;

    @ManyToMany(fetch = FetchType.LAZY, cascade ={ CascadeType.PERSIST, CascadeType.MERGE})
    @JsonIgnoreProperties("allergies")
    @JoinTable(name = "SYMPTOMS_LINK",
            joinColumns = {
                    @JoinColumn(name = "allergy_id", referencedColumnName = "allergy_Key")
            },
            inverseJoinColumns = {
                    @JoinColumn(name = "symptoms_id", referencedColumnName = "Symptom_Key")
            })
    private Set<Symptom> symptoms = new HashSet<>();

	public Integer getAllergy_Key() {
		return allergy_Key;
	}

	public void setAllergy_Key(Integer allergy_Key) {
		this.allergy_Key = allergy_Key;
	}

	public String getAlgNm() {
		return algNm;
	}

	public void setAlgNm(String algNm) {
		this.algNm = algNm;
	}

	public String getAlgGrv() {
		return algGrv;
	}

	public void setAlgGrv(String algGrv) {
		this.algGrv = algGrv;
	}

	public String getAlgDesc() {
		return algDesc;
	}

	public void setAlgDesc(String algDesc) {
		this.algDesc = algDesc;
	}

	public String getAlgTyp() {
		return algTyp;
	}

	public void setAlgTyp(String algTyp) {
		this.algTyp = algTyp;
	}

	public Integer getAllergyRcrdSts() {
		return allergyRcrdSts;
	}

	public void setAllergyRcrdSts(Integer allergyRcrdSts) {
		this.allergyRcrdSts = allergyRcrdSts;
	}

	public Set<Symptom> getSymptoms() {
		return symptoms;
	}

	public void setSymptoms(Set<Symptom> symptoms) {
		this.symptoms = symptoms;
	}

	
}
