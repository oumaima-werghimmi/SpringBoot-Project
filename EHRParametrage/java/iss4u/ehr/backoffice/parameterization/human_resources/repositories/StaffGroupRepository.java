package iss4u.ehr.backoffice.parameterization.human_resources.repositories;

import iss4u.ehr.backoffice.parameterization.human_resources.entities.StaffGrp.StaffGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StaffGroupRepository extends JpaRepository<StaffGroup, Long> {

    List<StaffGroup> findByGroupName(String groupName);


}
