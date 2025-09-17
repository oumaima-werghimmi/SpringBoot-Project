package iss4u.ehr.backoffice.parameterization.human_resources.services;


import java.util.List;
import java.util.Optional;

import iss4u.ehr.backoffice.parameterization.human_resources.entities.Staff.Staff;
import iss4u.ehr.backoffice.parameterization.human_resources.entities.StaffGrp.StaffGroup;

public interface StaffGrpService {
    StaffGroup createStaffGrp(StaffGroup staffGroup);
    List<StaffGroup> getAllStaffGrp();
     Optional<StaffGroup> getStaffGrpById(Long stgrpKey);
    StaffGroup updateStaffGrp(StaffGroup updatedStaffGrp, Long stgrpKey);
    void deleteStaffGrp( Long stgrpKey);
    List<StaffGroup> findStaffGrpByGroupName( String groupName);


    List<Staff> getChildElements(StaffGroup staffGrp);

    void addChildElement(Optional<StaffGroup> staffGrp, Staff staff);
}
