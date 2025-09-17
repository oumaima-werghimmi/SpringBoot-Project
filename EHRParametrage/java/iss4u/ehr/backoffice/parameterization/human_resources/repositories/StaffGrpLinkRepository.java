package iss4u.ehr.backoffice.parameterization.human_resources.repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import iss4u.ehr.backoffice.parameterization.human_resources.entities.StaffGrpLink;

import java.util.List;

@Repository
public interface StaffGrpLinkRepository extends JpaRepository<StaffGrpLink, Long> {
    //List<StaffGrpLink> findByStaffGroup_Id(Long stgrpky);
    Long findStaffGrpLinkKyByStaffGroupAndStaff(Long staffGroup, Long staff);

}
