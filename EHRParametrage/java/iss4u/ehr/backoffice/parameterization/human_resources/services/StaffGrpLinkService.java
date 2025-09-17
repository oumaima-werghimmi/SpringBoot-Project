package iss4u.ehr.backoffice.parameterization.human_resources.services;




import java.util.List;

import iss4u.ehr.backoffice.parameterization.human_resources.entities.StaffGrpLink;



public interface StaffGrpLinkService {

    List<StaffGrpLink> getAllStaffGrpLinks();

    void assignStaffToGroup(Long staffKy, Long staffGrpKy);

    void unassignStaffFromGroup(Long staffKy, Long staffGrpKy);
     void deleteStaffGrpLink(Long id) ;

     Long findStaffGrpLinkKyByStaffGrpKyAndStaffKy(Long staffGroup, Long staff) ;

}