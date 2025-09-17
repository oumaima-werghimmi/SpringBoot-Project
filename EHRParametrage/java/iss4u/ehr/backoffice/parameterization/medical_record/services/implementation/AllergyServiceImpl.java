package iss4u.ehr.backoffice.parameterization.medical_record.services.implementation;

import iss4u.ehr.backoffice.parameterization.human_resources.entities.StaffPassword;
import iss4u.ehr.backoffice.parameterization.human_resources.entities.Staff.Staff;
import iss4u.ehr.backoffice.parameterization.medical_record.entities.Allergy;
import iss4u.ehr.backoffice.parameterization.medical_record.entities.Symptom;
import iss4u.ehr.backoffice.parameterization.medical_record.repositories.AllergyRepository;
import iss4u.ehr.backoffice.parameterization.medical_record.repositories.SymptomRepository;
import iss4u.ehr.backoffice.parameterization.medical_record.services.AllergyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;

@Service
public class AllergyServiceImpl implements AllergyService {

    private final AllergyRepository allergyRepository;
    private final SymptomRepository symptomRepository;

    @Autowired
    public AllergyServiceImpl(AllergyRepository allergyRepository, SymptomRepository symptomRepository) {
        this.allergyRepository = allergyRepository;
        this.symptomRepository = symptomRepository;
    }


    @Override
    public void create(Allergy allergy) {
        this.allergyRepository.save(allergy);
    }

    @Override
    public List<Allergy> retrieveAllergies() {
        return this.allergyRepository.findAll();
    }

    @Override
    public Optional<Allergy> getAllergyByKy(Integer allergy_Key) {
        return this.allergyRepository.findById(allergy_Key);
    }

    @Override
    public void update(Allergy allergy) {
        this.allergyRepository.save(allergy);
    }

    @Override
    public void delete(Integer allergy_Key) {
        this.allergyRepository.deleteById(allergy_Key);
    }
   @Transactional
    public Allergy addAllergy(Allergy allergy, List<Integer> symptomsIds) {
        if (symptomsIds != null && !symptomsIds.isEmpty()) {
            List<Symptom> selectedSymptoms = symptomRepository.findAllById(symptomsIds);
            allergy.setSymptoms(new HashSet<>(selectedSymptoms));
        } else {
            // If no active ingredient IDs provided, set an empty set to clear any existing associations
            allergy.setSymptoms(new HashSet<>());
        }
        System.out.println("Symptoms IDs: " + symptomsIds);
        System.out.println("Allergy: " + allergy);
        // Save the medication to the database
        this.allergyRepository.save(allergy);
       return allergy;
   }


public AllergyRepository getAllergyRepository() {
	return allergyRepository;
}


public SymptomRepository getSymptomRepository() {
	return symptomRepository;
}


public Staff createStaff(Staff staff) {
	// TODO Auto-generated method stub
	return null;
}


public Optional<Staff> getStaffById(Long staffId) {
	// TODO Auto-generated method stub
	return null;
}


public Staff updateStaff(Long staffKey, Staff updatedStaff) {
	// TODO Auto-generated method stub
	return null;
}


public List<Staff> findStaffByFirstName(String firstName) {
	// TODO Auto-generated method stub
	return null;
}


public List<Staff> getAllStaffs() {
	// TODO Auto-generated method stub
	return null;
}


public void deleteStaff(Long staffKey) {
	// TODO Auto-generated method stub
	
}


public StaffPassword createStaffPassword(Optional<Staff> staff, StaffPassword password) {
	// TODO Auto-generated method stub
	return null;
}











    }