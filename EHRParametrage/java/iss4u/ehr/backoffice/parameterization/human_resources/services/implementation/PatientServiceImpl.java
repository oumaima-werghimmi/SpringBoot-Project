package iss4u.ehr.backoffice.parameterization.human_resources.services.implementation;
import java.util.List;
import java.util.Optional;

import javax.persistence.EntityNotFoundException;
import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import iss4u.ehr.backoffice.parameterization.human_resources.entities.Patient;
import iss4u.ehr.backoffice.parameterization.human_resources.repositories.PatientRepository;
import iss4u.ehr.backoffice.parameterization.human_resources.services.PatientService;


@Service
public class PatientServiceImpl implements PatientService {
    private final PatientRepository patientRepository;
    //inject staffRepository
    @Autowired
    public PatientServiceImpl(PatientRepository patientRepository ) {
        this.patientRepository = patientRepository;
    }

    @Override
    public Patient createPatient(Patient patient){
        return patientRepository.save(patient);
    }

    @Override
    public List<Patient> getAllPatients(){

        return patientRepository.findAll();
    }
    @Override

    public Optional<Patient> getPatientById(Long patientKey) {
        return patientRepository.findById(patientKey);
    }
    @Override

    public Patient updatePatient(Long patientkey,@RequestBody  Patient updatedPatient){
        Patient existingPatient = this.patientRepository.findById(patientkey)
                .orElseThrow(() -> new EntityNotFoundException("Patient with id" + patientkey+ "not found"));
        existingPatient.setFirstName(updatedPatient.getFirstName());
        existingPatient.setLastName(updatedPatient.getLastName());
        existingPatient.setGender(updatedPatient.getGender());
        existingPatient.setPhoneNumber(updatedPatient.getPhoneNumber());



        return this.patientRepository.save(existingPatient);

    }

    @Override
    @Transactional
    public void deletePatient(Long patientkey) {

       patientRepository.deleteById(patientkey);
    }



}
