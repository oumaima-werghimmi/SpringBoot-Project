package iss4u.ehr.backoffice.parameterization.prescription.entities;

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
@Table(name = "Active_Ingredients")
public class ActiveIngredient {
    @Id
    @Column(name = "Active_Ingredients_Key", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer ActiveIngredients_Key;

    @NotEmpty
    @Column(name = "Active_Ingredients_Value", nullable = false)  // Removed extra spaces
    private String Value;

    @ManyToMany(mappedBy = "activeIngredients", fetch = FetchType.LAZY)
    @JsonIgnoreProperties("ActiveIngredients")
    private Set<Medication> medications = new HashSet<>();

	public Integer getActiveIngredients_Key() {
		return ActiveIngredients_Key;
	}

	public void setActiveIngredients_Key(Integer activeIngredients_Key) {
		ActiveIngredients_Key = activeIngredients_Key;
	}

	public String getValue() {
		return Value;
	}

	public void setValue(String value) {
		Value = value;
	}

	public Set<Medication> getMedications() {
		return medications;
	}

	public void setMedications(Set<Medication> medications) {
		this.medications = medications;
	}


}
