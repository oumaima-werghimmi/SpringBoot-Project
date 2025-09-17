package iss4u.ehr.backoffice.parameterization.medical_record.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import javax.validation.constraints.NotEmpty;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "Symptoms")
public class Symptom {
    @Id
    @Column(name = "Symptom_Key", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer symptom_Key;
    @NotEmpty
    @Column(name = "valueName", nullable = false)  // Removed extra spaces
    private String symName;
    @ManyToMany(mappedBy = "symptoms", fetch = FetchType.LAZY)
    @JsonIgnoreProperties("Symptoms")
    private Set<Allergy> allergies = new HashSet<>();
	public Integer getSymptom_Key() {
		return symptom_Key;
	}
	public void setSymptom_Key(Integer symptom_Key) {
		this.symptom_Key = symptom_Key;
	}
	public String getSymName() {
		return symName;
	}
	public void setSymName(String symName) {
		this.symName = symName;
	}
	public Set<Allergy> getAllergies() {
		return allergies;
	}
	public void setAllergies(Set<Allergy> allergies) {
		this.allergies = allergies;
	}
	
    
    

}
