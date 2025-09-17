package iss4u.ehr.backoffice.parameterization.medical_record.entities;

import lombok.*;

import javax.persistence.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Getter
@Setter
@Entity
@Table(name = "DiseaseCode")
public class DiseaseCode {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer disease_Key;

    @Column(name = "Chapter", nullable = false)
    private String chapter;

    @Column(name = "Name", nullable = false)
    private String name;

    @Column(name = "Code", nullable = false)
    private String code;

    @Column(name = "Category", nullable = false)
    private String category;

    @Column(name = "Sub_Category", nullable = false)
    private String subCategory;

    @Column(name = "Bloc", nullable = false)
    private String bloc;

    @Column(name="DiseaseCodeRcrdSts", nullable=false)
    private Integer diseaseCodeRcrdSts ;

	public Integer getDisease_Key() {
		return disease_Key;
	}

	public void setDisease_Key(Integer disease_Key) {
		this.disease_Key = disease_Key;
	}

	public String getChapter() {
		return chapter;
	}

	public void setChapter(String chapter) {
		this.chapter = chapter;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getSubCategory() {
		return subCategory;
	}

	public void setSubCategory(String subCategory) {
		this.subCategory = subCategory;
	}

	public String getBloc() {
		return bloc;
	}

	public void setBloc(String bloc) {
		this.bloc = bloc;
	}

	public Integer getDiseaseCodeRcrdSts() {
		return diseaseCodeRcrdSts;
	}

	public void setDiseaseCodeRcrdSts(Integer diseaseCodeRcrdSts) {
		this.diseaseCodeRcrdSts = diseaseCodeRcrdSts;
	}

	

}


