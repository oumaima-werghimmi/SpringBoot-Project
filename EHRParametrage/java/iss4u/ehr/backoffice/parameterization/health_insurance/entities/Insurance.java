package iss4u.ehr.backoffice.parameterization.health_insurance.entities;



import java.util.Date;

import javax.persistence.*;


import lombok.*;


@AllArgsConstructor
@NoArgsConstructor
@Data
@Getter
@Setter
@Entity
@Table(name = "Insurance")
public class Insurance {
    @Id
    @Column(name="Insurance_Ky", nullable=false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long insKy;
    @Column(name="Name_insurance", nullable=false)
    private String insNm ;
    @Column(name="Number_insurance", nullable=false)
    private Integer insNumber ;
    @Column(name="Name_policy", nullable=false)
    private String policyNm;
    @Column(name="Number_policy", nullable=false)
    private Integer policyNum ;
    @Column(name="Website", nullable=false)
    private String website ;
    @Column(name="Type_policy", nullable=false)
    private PolicyType policyType;
    @Column(name="Contact_person_name", nullable=false)
    private String contactPersonName;
    @Column(name="Contact_person_email", nullable=false)
    private String contactPersonEmail;
    @Column(name="Contact_person_phone_number", nullable=false)
    private Integer  phone ;
    //
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name="Insurance_UnxTmCrt", nullable=true)
    private Date insuranceUnxTmCrt ;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name="Insurance_UnxTmUpdt", nullable = true)
    private Date insuranceUnxTmUpdt;

    @Column(name = "insurance_rcrd_sts", nullable = true)
    private Integer insuranceRcrdSts;
    @PrePersist
    protected void onCreate() {
        if (insuranceUnxTmCrt == null) {
            insuranceUnxTmCrt = new Date();
        }
        if (insuranceUnxTmUpdt == null) {
            insuranceUnxTmUpdt = new Date();
        }
    }

    @PreUpdate
    protected void onUpdate() {
        if (insuranceUnxTmUpdt == null) {
            insuranceUnxTmUpdt = new Date();
        }
    }

	public Long getInsKy() {
		return insKy;
	}

	public void setInsKy(Long insKy) {
		this.insKy = insKy;
	}

	public String getInsNm() {
		return insNm;
	}

	public void setInsNm(String insNm) {
		this.insNm = insNm;
	}

	public Integer getInsNumber() {
		return insNumber;
	}

	public void setInsNumber(Integer insNumber) {
		this.insNumber = insNumber;
	}

	public String getPolicyNm() {
		return policyNm;
	}

	public void setPolicyNm(String policyNm) {
		this.policyNm = policyNm;
	}

	public Integer getPolicyNum() {
		return policyNum;
	}

	public void setPolicyNum(Integer policyNum) {
		this.policyNum = policyNum;
	}

	public String getWebsite() {
		return website;
	}

	public void setWebsite(String website) {
		this.website = website;
	}

	public PolicyType getPolicyType() {
		return policyType;
	}

	public void setPolicyType(PolicyType policyType) {
		this.policyType = policyType;
	}

	public String getContactPersonName() {
		return contactPersonName;
	}

	public void setContactPersonName(String contactPersonName) {
		this.contactPersonName = contactPersonName;
	}

	public String getContactPersonEmail() {
		return contactPersonEmail;
	}

	public void setContactPersonEmail(String contactPersonEmail) {
		this.contactPersonEmail = contactPersonEmail;
	}

	public Integer getPhone() {
		return phone;
	}

	public void setPhone(Integer phone) {
		this.phone = phone;
	}

	public Date getInsuranceUnxTmCrt() {
		return insuranceUnxTmCrt;
	}

	public void setInsuranceUnxTmCrt(Date insuranceUnxTmCrt) {
		this.insuranceUnxTmCrt = insuranceUnxTmCrt;
	}

	public Date getInsuranceUnxTmUpdt() {
		return insuranceUnxTmUpdt;
	}

	public void setInsuranceUnxTmUpdt(Date insuranceUnxTmUpdt) {
		this.insuranceUnxTmUpdt = insuranceUnxTmUpdt;
	}

	public Integer getInsuranceRcrdSts() {
		return insuranceRcrdSts;
	}

	public void setInsuranceRcrdSts(Integer insuranceRcrdSts) {
		this.insuranceRcrdSts = insuranceRcrdSts;
	}




}