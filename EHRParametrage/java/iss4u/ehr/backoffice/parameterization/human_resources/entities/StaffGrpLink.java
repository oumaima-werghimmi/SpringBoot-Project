package iss4u.ehr.backoffice.parameterization.human_resources.entities;


import com.fasterxml.jackson.annotation.JsonIgnore;

import iss4u.ehr.backoffice.parameterization.human_resources.entities.Staff.Staff;
import iss4u.ehr.backoffice.parameterization.human_resources.entities.Staff.TypeStaff;
import iss4u.ehr.backoffice.parameterization.human_resources.entities.StaffGrp.StaffGroup;
import lombok.*;

import javax.persistence.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "Staff_Grp_Link")
public class StaffGrpLink {
    @Id

    @Column(name="staffGrpLinkKy", nullable=false)  //StaffGrpLink_Ky
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long staffGrpLinkKy;


    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "staffGroup") //StaffGrp_Ky
    private StaffGroup staffGroup;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "staff") //Staff_Ky
    private Staff staff;

    public StaffGrpLink(StaffGroup randomStaffGroup, Staff staff) {
        this.staffGroup = randomStaffGroup;
        this.staff = staff;
    }

	public Long getStaffGrpLinkKy() {
		return staffGrpLinkKy;
	}

	public void setStaffGrpLinkKy(Long staffGrpLinkKy) {
		this.staffGrpLinkKy = staffGrpLinkKy;
	}

	public StaffGroup getStaffGroup() {
		return staffGroup;
	}

	public void setStaffGroup(StaffGroup staffGroup) {
		this.staffGroup = staffGroup;
	}

	public Staff getStaff() {
		return staff;
	}

	public void setStaff(Staff staff) {
		this.staff = staff;
	}
    

}

