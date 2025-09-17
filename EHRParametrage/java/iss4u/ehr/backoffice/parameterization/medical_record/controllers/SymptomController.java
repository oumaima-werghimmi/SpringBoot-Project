package iss4u.ehr.backoffice.parameterization.medical_record.controllers;

import iss4u.ehr.backoffice.parameterization.medical_record.entities.Symptom;
import iss4u.ehr.backoffice.parameterization.medical_record.services.implementation.SymptomServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController // combination between "@Controller" and "@Body response"
@RequestMapping("/symptoms")
public class SymptomController {
    @Autowired
    private SymptomServiceImpl symptomService;
    @PostMapping("/create")
    public ResponseEntity<Symptom> createSymptom(@RequestBody Symptom symptom){
        Symptom savedSymptom = symptomService.createSymptom(symptom) ;
        return new ResponseEntity<Symptom>(savedSymptom, HttpStatus.CREATED);
    }
    //Get all Active Ingredients with medications
    @GetMapping("/allWithAllergies")
    public List<Symptom> getAllSymptomsWithAllergies(){
        return symptomService.getAllSymptoms();
    }
    //Get all ActiveIngredients without medications
    @GetMapping("/all")
    public List<Symptom> getAllSymptoms(){
        List<Symptom> listeSy = new ArrayList<>();
        listeSy = symptomService.getAllSymptoms();
        for (Symptom symptom : listeSy){
            symptom.setAllergies(null);
        }
        return listeSy;
    }
    @PutMapping("/{id}")
    public Symptom updateSymptom(@RequestBody Symptom symptom, @PathVariable("id") Integer symptom_Key){
        return this.symptomService.updateSymptom(symptom, symptom_Key);
    }
    @DeleteMapping("{id}")
    public ResponseEntity<Symptom> deleteSymptomById(@PathVariable("id") Integer symptom_Key) {
        return this.symptomService.deleteSymptomById(symptom_Key);
    }
    @GetMapping("/id/{id}")
    public Symptom findSymptomById(@PathVariable Integer id){
        return this.symptomService.findSymptomById(id);
    }


}
