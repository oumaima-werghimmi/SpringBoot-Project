package iss4u.ehr.backoffice.parameterization.human_resources.services;



import java.util.List;
import java.util.Optional;

import iss4u.ehr.backoffice.parameterization.human_resources.entities.Patient;

public interface PatientService {

        Patient createPatient(Patient patient);

        List<Patient> getAllPatients();
        Optional<Patient> getPatientById(Long patientKey);
        Patient updatePatient(Long patientKey, Patient updatedPatient);
        void deletePatient(Long patientKey);

}
