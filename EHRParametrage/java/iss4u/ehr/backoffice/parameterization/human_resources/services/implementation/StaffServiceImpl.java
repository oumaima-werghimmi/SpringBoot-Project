package iss4u.ehr.backoffice.parameterization.human_resources.services.implementation;




import java.util.List;
import java.util.Optional;

import javax.persistence.EntityNotFoundException;
import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import iss4u.ehr.backoffice.parameterization.human_resources.entities.StaffPassword;
import iss4u.ehr.backoffice.parameterization.human_resources.entities.Staff.Staff;
import iss4u.ehr.backoffice.parameterization.human_resources.repositories.StaffGrpLinkRepository;
import iss4u.ehr.backoffice.parameterization.human_resources.repositories.StaffPasswordRepository;
import iss4u.ehr.backoffice.parameterization.human_resources.repositories.StaffRepository;
import iss4u.ehr.backoffice.parameterization.human_resources.services.StaffService;


@Service
public class StaffServiceImpl implements StaffService {
    private final StaffRepository staffRepository;
    private final StaffPasswordRepository staffPasswordRepository;
    private StaffGrpLinkRepository staffGrpLinkRepository;
    //inject staffRepository
    @Autowired
    public StaffServiceImpl(StaffRepository staffRepository, StaffPasswordRepository staffPasswordRepository) {
        this.staffRepository = staffRepository;
        this.staffPasswordRepository = staffPasswordRepository;
    }

    @Override
    public Staff createStaff(Staff staff){
       return staffRepository.save(staff);
    }

    @Override
    public StaffPassword createStaffPassword(Optional<Staff> staffOptional, StaffPassword password) {
        if (staffOptional.isEmpty()) {
            throw new IllegalArgumentException("Staff not found");
        }

        Staff staff = staffOptional.get();
        password.setStaff(staff);
        return staffPasswordRepository.save(password);
    }
    @Override
    public List<Staff> getAllStaffs(){

        return staffRepository.findAll();
    }
    @Override

    public Optional<Staff> getStaffById(Long staffKey) {
        return staffRepository.findById(staffKey);
    }
    @Override

    public Staff updateStaff(Long staffkey,@RequestBody  Staff updatedStaff){
        Staff existingStaff = this.staffRepository.findById(staffkey)
                .orElseThrow(() -> new EntityNotFoundException("Staff with id" + staffkey+ "not found"));
        //existingStaff.setUserImage(updatedStaff.getUserImage());
        existingStaff.setFirstName(updatedStaff.getFirstName());
        existingStaff.setLastName(updatedStaff.getLastName());
        existingStaff.setProfessionalEmail(updatedStaff.getProfessionalEmail());
        existingStaff.setIdentifier(updatedStaff.getIdentifier());
        existingStaff.setInitials(updatedStaff.getInitials());
        existingStaff.setSignature(updatedStaff.getSignature());
      //existingStaff.setColor(updatedStaff.getColor());
        existingStaff.setGender(updatedStaff.getGender());
        existingStaff.setTypeStaff(updatedStaff.getTypeStaff());

        //existingStaff.setUserUnxTmUpdt(updatedStaff.getUserUnxTmUpdt());
       return this.staffRepository.save(existingStaff);

    }

    @Override
    @Transactional
    public void deleteStaff(Long staffKy) {

        staffRepository.deleteById(staffKy);
    }
    public List<Staff> findStaffByFirstName( String firstName) {
        return staffRepository.findByFirstName(firstName);
    }



}
