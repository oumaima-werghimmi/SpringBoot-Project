package iss4u.ehr.backoffice.parameterization.human_resources.services.implementation;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import iss4u.ehr.backoffice.parameterization.human_resources.entities.StaffGrpLink;
import iss4u.ehr.backoffice.parameterization.human_resources.entities.Staff.Staff;
import iss4u.ehr.backoffice.parameterization.human_resources.entities.StaffGrp.StaffGroup;
import iss4u.ehr.backoffice.parameterization.human_resources.repositories.StaffGroupRepository;
import iss4u.ehr.backoffice.parameterization.human_resources.repositories.StaffGrpLinkRepository;
import iss4u.ehr.backoffice.parameterization.human_resources.repositories.StaffRepository;
import iss4u.ehr.backoffice.parameterization.human_resources.services.StaffGrpService;

@Service
public class StaffGrpServiceImpl implements StaffGrpService {
    //inject staffGroupRepository
    @Autowired
     private final StaffGroupRepository staffGroupRepository;

    @Autowired
    private final StaffRepository staffRepository;
    @Autowired
     private final StaffGrpLinkRepository staffGrpLinkRepository;
    @Autowired
    public StaffGrpServiceImpl(StaffGroupRepository staffGrpRepository, StaffRepository staffRepository, StaffGrpLinkRepository staffGrpLinkRepository) {
        this.staffGroupRepository = staffGrpRepository;
        this.staffRepository = staffRepository;
        this.staffGrpLinkRepository = staffGrpLinkRepository;

    }

    @Override
    public StaffGroup createStaffGrp(StaffGroup staffGroup){
        return staffGroupRepository.save(staffGroup);
    }
    @Override
    public List<StaffGroup> getAllStaffGrp(){
        return this.staffGroupRepository.findAll();
    }
    @Override
    public Optional<StaffGroup> getStaffGrpById(Long stgrpKey){
        return this.staffGroupRepository.findById(stgrpKey);
    }
    @Override
    public StaffGroup updateStaffGrp(StaffGroup updatedStaffGrp, Long stgrpKey) {

        StaffGroup existingStaffGrp = staffGroupRepository.findById(stgrpKey)
                .orElseThrow(() -> new EntityNotFoundException("Staff Group with id " + stgrpKey + " not found"));

        existingStaffGrp.setGroupName(updatedStaffGrp.getGroupName());
        existingStaffGrp.setType(updatedStaffGrp.getType());
        existingStaffGrp.setPrivilege(updatedStaffGrp.isPrivilege());
        //existingStaffGrp.setStaffGrpLinks(updatedStaffGrp.getStaffGrpLinks());
        return staffGroupRepository.save(existingStaffGrp);
    }

    @Override
    /*public ResponseEntity<StaffGroup> deleteStaffGrp(@PathVariable("id") Long stgrpKey){
        StaffGroup existingStaffGrp = this.staffGroupRepository.findById(stgrpKey)
                .orElseThrow(() -> new ResourceNotFoundException("Staff Group not found with id :" + stgrpKey));
        this.staffGroupRepository.delete(existingStaffGrp);
        return ResponseEntity.ok().build();
    }*/
    public void deleteStaffGrp(Long stgrpKey) {
        staffGroupRepository.deleteById(stgrpKey);
    }
    @Override
    public List<StaffGroup> findStaffGrpByGroupName( String groupName) {
        return staffGroupRepository.findByGroupName(groupName);
    }


    @Override
    public List<Staff> getChildElements(StaffGroup staffGroup) {
        Optional<StaffGroup> staffGrpOptional = staffGroupRepository.findById(staffGroup.getStgrpKey());

        if(staffGrpOptional.isPresent()) {
            return staffGrpOptional.get().getStaffs();
        }
        return new ArrayList<>();
    }


    @Override
    public void addChildElement(Optional<StaffGroup> staffGrpOptional, Staff staff) {
        if (staffGrpOptional.isPresent()) {

            staffRepository.save(staff);
            StaffGroup staffGrp = staffGrpOptional.get();
            StaffGrpLink staffGrpLink = new StaffGrpLink(staffGrp, staff);

            staffGrpLink.setStaffGroup(staffGrp);
            staffGrpLink.setStaff(staff);
            staffGrp.getStaffGrpLinks().add(staffGrpLink);
            staff.getStaffGrpLinks().add(staffGrpLink);
            //staffGroupRepository.save(staffGrp);
           staffGrpLinkRepository.save(staffGrpLink);
           // staff.setStaffGrpLinks(staffGrp.getStaffGrpLinks());
        } else {
            throw new EntityNotFoundException("Staff Group not found");
        }
    }
}
