package iss4u.ehr.backoffice.parameterization.human_resources.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;

import iss4u.ehr.backoffice.parameterization.human_resources.entities.Staff.Staff;
import lombok.*;

import javax.persistence.*;
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Getter
@Setter
@Entity
@Table(name = "Staff_Password")
public class StaffPassword {
    @Id

    @Column(name="StaffPwd_Ky", nullable=false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long staffPwdKy;

    @Column(name="StaffPwd_Txt", nullable=false)
    private String staffPwdTxt ;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name="StaffPwd_UnxTmBgn", nullable=false)
    private Date staffPwdUnxtmbgn ;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name="StaffPwd_UnxTmEnd", nullable=false)
    private Date staffPwdUnxtmend ;

    // ( RELATIONSHIP )
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "Staff_Ky")
    private Staff staff;

	public Long getStaffPwdKy() {
		return staffPwdKy;
	}

	public void setStaffPwdKy(Long staffPwdKy) {
		this.staffPwdKy = staffPwdKy;
	}

	public String getStaffPwdTxt() {
		return staffPwdTxt;
	}

	public void setStaffPwdTxt(String staffPwdTxt) {
		this.staffPwdTxt = staffPwdTxt;
	}

	public Date getStaffPwdUnxtmbgn() {
		return staffPwdUnxtmbgn;
	}

	public void setStaffPwdUnxtmbgn(Date staffPwdUnxtmbgn) {
		this.staffPwdUnxtmbgn = staffPwdUnxtmbgn;
	}

	public Date getStaffPwdUnxtmend() {
		return staffPwdUnxtmend;
	}

	public void setStaffPwdUnxtmend(Date staffPwdUnxtmend) {
		this.staffPwdUnxtmend = staffPwdUnxtmend;
	}

	public Staff getStaff() {
		return staff;
	}

	public void setStaff(Staff staff) {
		this.staff = staff;
	}


    
}