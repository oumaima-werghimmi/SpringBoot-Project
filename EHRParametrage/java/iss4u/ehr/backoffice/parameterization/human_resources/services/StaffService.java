package iss4u.ehr.backoffice.parameterization.human_resources.services;

import java.util.List;
import java.util.Optional;

import iss4u.ehr.backoffice.parameterization.human_resources.entities.StaffPassword;
import iss4u.ehr.backoffice.parameterization.human_resources.entities.Staff.Staff;

public interface StaffService {

    Staff createStaff(Staff staff);

    List<Staff> getAllStaffs();
    Optional<Staff> getStaffById(Long staffKey);
    Staff updateStaff(Long staffKey, Staff updatedStaff);
   void deleteStaff(Long staffKey);
    /*List<Staff> findStaffByIds(List<Long> staffIds);*/

    StaffPassword createStaffPassword(Optional<Staff> staff, StaffPassword password);
    List<Staff> findStaffByFirstName(String firstName);
   // List<Staff> getAssignedStaffByGroupId(Long staffGroupId) ;
}
