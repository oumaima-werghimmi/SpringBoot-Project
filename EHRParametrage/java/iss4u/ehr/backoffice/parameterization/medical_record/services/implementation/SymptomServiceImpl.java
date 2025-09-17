package iss4u.ehr.backoffice.parameterization.medical_record.services.implementation;

import iss4u.ehr.backoffice.parameterization.medical_record.entities.Symptom;
import iss4u.ehr.backoffice.parameterization.medical_record.repositories.SymptomRepository;
import iss4u.ehr.backoffice.parameterization.medical_record.services.SymptomService;
import iss4u.ehr.backoffice.parameterization.prescription.exceptions.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class SymptomServiceImpl implements SymptomService {
    @Autowired
    private SymptomRepository symptomRepository;

    public Symptom createSymptom(Symptom symptom){
        return symptomRepository.save(symptom);
    }
    public List<Symptom> getAllSymptoms() {
        return this.symptomRepository.findAll();
    }
    public Symptom updateSymptom(@RequestBody Symptom symptom, Integer Id){
        Symptom existingSymptom = this.symptomRepository.findById(Id)
                .orElseThrow(() -> new ResourceNotFoundException(" this Active ingredient with the Active_Ingredient_Key: "+ Id + " is not found"));
        existingSymptom.setSymName(symptom.getSymName());
        return this.symptomRepository.save(existingSymptom);
    }
    public ResponseEntity<Symptom> deleteSymptomById (Integer Id){
        Symptom existingSymptom = this.symptomRepository.findById(Id)
                .orElseThrow(() -> new ResourceNotFoundException("Active Ingredient not found with the ActiveIngredients_Key: "+ Id));
        this.symptomRepository.delete(existingSymptom);
        return ResponseEntity.ok().build();
    }
    public Symptom findSymptomById(Integer Id){
        return this.symptomRepository.findById(Id)
                .orElseThrow(() -> new ResourceNotFoundException("Active Ingredient not found with ActiveIngredients_key : " + Id));
    }
   /* public Optional<ActiveIngredient> findActiveIngredientByValue(String value){
        return activeIngredientsRepository.findByValueName(value);
    }*/
    /*public ActiveIngredient findActiveIngredientById(Integer Id){
    String sql = "SELECT * FROM activeIngredients WHERE ActiveIngredients_Key =Id";
    return jdbcTemplate.query(sql, new Object[]{Id}, (resultSet, rowNum) -> {
    ActiveIngredient activeIngredient = new ActiveIngredient();
    activeIngredient.setActiveIngredients_Key(resultSet.getString("value"));
    }
    })*/
}
