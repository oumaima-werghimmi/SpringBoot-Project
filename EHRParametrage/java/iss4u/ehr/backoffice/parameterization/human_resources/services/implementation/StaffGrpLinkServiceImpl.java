package iss4u.ehr.backoffice.parameterization.human_resources.services.implementation;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import iss4u.ehr.backoffice.parameterization.human_resources.entities.StaffGrpLink;
import iss4u.ehr.backoffice.parameterization.human_resources.entities.Staff.Staff;
import iss4u.ehr.backoffice.parameterization.human_resources.entities.StaffGrp.StaffGroup;
import iss4u.ehr.backoffice.parameterization.human_resources.repositories.StaffGroupRepository;
import iss4u.ehr.backoffice.parameterization.human_resources.repositories.StaffGrpLinkRepository;
import iss4u.ehr.backoffice.parameterization.human_resources.repositories.StaffRepository;
import iss4u.ehr.backoffice.parameterization.human_resources.services.StaffGrpLinkService;

@Service
public class StaffGrpLinkServiceImpl implements StaffGrpLinkService {
    @Autowired
    private StaffGrpLinkRepository staffGroupLinkRepository;
    private final StaffRepository staffRepository;
    private final StaffGrpLinkRepository staffGrpLinkRepository;
    private final StaffGroupRepository staffGroupRepository ;

    public StaffGrpLinkServiceImpl(StaffGrpLinkRepository staffGroupLinkRepository, StaffRepository staffRepository, StaffGrpLinkRepository staffGrpLinkRepository, StaffGroupRepository staffGroupRepository) {
        this.staffGroupLinkRepository = staffGroupLinkRepository;
        this.staffRepository = staffRepository;
        this.staffGrpLinkRepository = staffGrpLinkRepository;
        this.staffGroupRepository = staffGroupRepository;
    }

    @Override
    public List<StaffGrpLink> getAllStaffGrpLinks() {
        return staffGrpLinkRepository.findAll();
    }
    @Override
    public void assignStaffToGroup(Long staffKy, Long staffGrpKy) {
        Optional<Staff> staffOptional = staffRepository.findById(staffKy);
        Optional<StaffGroup> staffGrpOptional = staffGroupRepository.findById(staffGrpKy);

        if (staffOptional.isPresent() && staffGrpOptional.isPresent()) {
            Staff staff = staffOptional.get();
            StaffGroup staffGrp = staffGrpOptional.get();

            StaffGrpLink staffGrpLink = new StaffGrpLink(staffGrp, staff);
            staffGrpLink.setStaff(staff);
            staffGrpLink.setStaffGroup(staffGrp);

            staff.getStaffGrpLinks().add(staffGrpLink);
            staffGrp.getStaffGrpLinks().add(staffGrpLink);

            staffRepository.save(staff);
            staffGroupRepository.save(staffGrp);

            staffGrpLinkRepository.save(staffGrpLink);
        } else {
            throw new IllegalArgumentException("Staff or StaffGroup not found. Please provide valid IDs.");
        }
    }
    @Override
    public void unassignStaffFromGroup(Long staffKy, Long staffGrpKy) {
        Optional<Staff> staffOptional = staffRepository.findById(staffKy);
        Optional<StaffGroup> staffGrpOptional = staffGroupRepository.findById(staffGrpKy);

        if (staffOptional.isPresent() && staffGrpOptional.isPresent()) {
            Staff staff = staffOptional.get();
            StaffGroup staffGrp = staffGrpOptional.get();

            StaffGrpLink staffGrpLinkToRemove = null;
            for (StaffGrpLink staffGrpLink : staff.getStaffGrpLinks()) {
                if (staffGrpLink.getStaffGroup().equals(staffGrp)) {
                    staffGrpLinkToRemove = staffGrpLink;
                    break;
                }
            }

            if (staffGrpLinkToRemove != null) {
                staff.getStaffGrpLinks().remove(staffGrpLinkToRemove);
                staffGrp.getStaffGrpLinks().remove(staffGrpLinkToRemove);

                staffRepository.save(staff);
                staffGroupRepository.save(staffGrp);

                staffGrpLinkRepository.delete(staffGrpLinkToRemove);
            }
        } else {
            throw new IllegalArgumentException("Staff or StaffGroup not found. Please provide valid IDs.");
        }
    }
    @Override
    public void deleteStaffGrpLink(Long id) {
        staffGrpLinkRepository.deleteById(id);
    }
@Override
    public Long findStaffGrpLinkKyByStaffGrpKyAndStaffKy(Long staffGroup, Long staff) {
        return staffGrpLinkRepository.findStaffGrpLinkKyByStaffGroupAndStaff(staffGroup, staff);
    }
}