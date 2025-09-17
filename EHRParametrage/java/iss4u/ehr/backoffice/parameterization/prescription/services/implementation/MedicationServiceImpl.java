package iss4u.ehr.backoffice.parameterization.prescription.services.implementation;


import iss4u.ehr.backoffice.parameterization.prescription.entities.ActiveIngredient;
import iss4u.ehr.backoffice.parameterization.prescription.entities.Medication;
import iss4u.ehr.backoffice.parameterization.prescription.exceptions.ResourceNotFoundException;
import iss4u.ehr.backoffice.parameterization.prescription.repositories.ActiveIngredientsRepository;
import iss4u.ehr.backoffice.parameterization.prescription.repositories.MedicationRepository;
import iss4u.ehr.backoffice.parameterization.prescription.services.MedicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class MedicationServiceImpl implements MedicationService {
    // Inject MedicationRepository
    @Autowired
    private final MedicationRepository medicationRepository;
    private final ActiveIngredientsRepository activeIngredientsRepository;

    public MedicationServiceImpl(MedicationRepository medicationRepository, ActiveIngredientsRepository activeIngredientsRepository) {
        this.medicationRepository = medicationRepository;
        this.activeIngredientsRepository = activeIngredientsRepository;
    }

    public void addActiveIngredientToMedication(Integer medicationId, Integer ActiveIngredientId){
        Medication medication = medicationRepository.findById(medicationId).orElseThrow(() -> new RuntimeException("Medication not found"));
        ActiveIngredient activeIngredient = activeIngredientsRepository.findById(ActiveIngredientId).orElseThrow(() ->new RuntimeException(" Active ingredient not found"));

        medication.getActiveIngredients().add(activeIngredient);
        activeIngredient.getMedications().add(medication);

        medicationRepository.save(medication);
        activeIngredientsRepository.save(activeIngredient);

    }


   public void removeActiveIngredientFromMedication(Integer medicationId, Integer ActiveIngredientId){
        Medication medication = medicationRepository.findById(medicationId).orElseThrow(() -> new RuntimeException("Medication not found"));
        ActiveIngredient activeIngredient = activeIngredientsRepository.findById(ActiveIngredientId).orElseThrow(() ->new RuntimeException(" Active ingredient not found"));

        // Remove the activeIngredient from the medication's activeIngredients
        medication.getActiveIngredients().remove(activeIngredient);
        // Remove the medication from activeIngredient's medications
        activeIngredient.getMedications().remove(medication);

        medicationRepository.save(medication);
        activeIngredientsRepository.save(activeIngredient);
    }

    public Medication createMedication(Medication medication) {
        return medicationRepository.save(medication);
    }

    public List<Medication> getAllMedications(){return medicationRepository.findAll();}
   public  Medication getMedicationById(Integer Id){
        return this.medicationRepository.findById(Id)
                .orElseThrow(() -> new ResourceNotFoundException("Medication not found with Medication_Key : " + Id));
    }


    public Medication updateMedication(@RequestBody Medication medication, Integer Id){
        Medication existingMedication = this.medicationRepository.findById(Id)
                .orElseThrow(() -> new ResourceNotFoundException("Medication not found with Medication_Key : " + Id));
        existingMedication.setCode(medication.getCode());
        existingMedication.setName(medication.getName());
        existingMedication.setType(medication.getType());
        existingMedication.setDosageForm(medication.getDosageForm());
        existingMedication.setForce(medication.getForce());
        return this.medicationRepository.save(existingMedication);

    }
    public ResponseEntity<Medication> deleteMedicationById(Integer Id){
        Medication existingMedication = this.medicationRepository.findById(Id)
                .orElseThrow(() -> new ResourceNotFoundException("Medication not found with Medication_Key : "+ Id));
                 this.medicationRepository.delete(existingMedication);
                 return ResponseEntity.ok().build();

    }

   public Medication findMedicationById(Integer Id){
        return medicationRepository.findById(Id)
                .orElseThrow(() -> new ResourceNotFoundException("Medication not found with id : " + Id));
   }
   public  Medication findMedicationByName(String name) {
       return medicationRepository.findMedicationByName(name);
   }
    public Medication findMedicationByCode(String code){ return  medicationRepository.findMedicationByCode(code);}
    public List<Medication>  findMedicationByDosageForm(String dosageForm){return  medicationRepository.findMedicationByDosageForm(dosageForm);}
    public List<Medication> findMedicationByForce(Float force){return medicationRepository.findMedicationByForce(force);}



}