package iss4u.ehr.backoffice.parameterization.human_resources.entities.Staff;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Size;

import iss4u.ehr.backoffice.parameterization.human_resources.entities.Appointment;
import iss4u.ehr.backoffice.parameterization.human_resources.entities.StaffGrpLink;
import iss4u.ehr.backoffice.parameterization.human_resources.entities.StaffPassword;
import iss4u.ehr.backoffice.parameterization.human_resources.entities.User;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "staffs")
public class Staff extends User {

    /*pour faire the primery key
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer StaffKey;*/


    @Email
    @Column(name = "professionalEmail")
    private String professionalEmail;
    @Column(name = "ischeked")
    private boolean ischeked;
    @Size(min = 2, message = "Identifier have atleast 2 characters")
    @Column(name = "identifier")
    private String identifier;

    @Size(min = 2, message = "Initials have atleast 2 characters")
    @Column(name = "initials")
    private String initials;
    @Size(min = 2, message = "signature have atleast 2 characters")
    @Column(name = "signature")
    private String signature;

    @NotEmpty
    @Column(name = "TypeStaff")
    @Enumerated(EnumType.STRING)
    private TypeStaff typeStaff;

    @Size(min = 2, message = "color have atleast 2 characters")
    @Column(name = "color")
    private String color;

    public Staff(String professionalEmail, String identifier, String initials, String signature, String color) {

        this.professionalEmail = professionalEmail;
        this.identifier = identifier;
        this.initials = initials;
        this.signature = signature;
        this.color = color;
    }
  public Staff() {
		// TODO Auto-generated constructor stub
	}
/*  Set<StaffGroup> likes;*/
  @OneToMany(mappedBy = "staff")
  private List<StaffGrpLink> staffGrpLinks = new ArrayList<>();
    @OneToMany(mappedBy = "staff")
    private List<Appointment> appointments = new ArrayList<>();
    @OneToMany(mappedBy = "staff")
    private List<StaffPassword> staffPasswords = new ArrayList<>();

	public String getProfessionalEmail() {
		return professionalEmail;
	}
	public void setProfessionalEmail(String professionalEmail) {
		this.professionalEmail = professionalEmail;
	}
	public boolean isIscheked() {
		return ischeked;
	}
	public void setIscheked(boolean ischeked) {
		this.ischeked = ischeked;
	}
	public String getIdentifier() {
		return identifier;
	}
	public void setIdentifier(String identifier) {
		this.identifier = identifier;
	}
	public String getInitials() {
		return initials;
	}
	public void setInitials(String initials) {
		this.initials = initials;
	}
	public String getSignature() {
		return signature;
	}
	public void setSignature(String signature) {
		this.signature = signature;
	}
	public TypeStaff getTypeStaff() {
		return typeStaff;
	}
	public void setTypeStaff(TypeStaff typeStaff) {
		this.typeStaff = typeStaff;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public List<StaffGrpLink> getStaffGrpLinks() {
		return staffGrpLinks;
	}
	public void setStaffGrpLinks(List<StaffGrpLink> staffGrpLinks) {
		this.staffGrpLinks = staffGrpLinks;
	}
	public List<Appointment> getAppointments() {
		return appointments;
	}
	public void setAppointments(List<Appointment> appointments) {
		this.appointments = appointments;
	}
	public List<StaffPassword> getStaffPasswords() {
		return staffPasswords;
	}
	public void setStaffPasswords(List<StaffPassword> staffPasswords) {
		this.staffPasswords = staffPasswords;
	}


}

