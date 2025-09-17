package iss4u.ehr.backoffice.parameterization.prescription.services.implementation;

import iss4u.ehr.backoffice.parameterization.prescription.exceptions.ResourceNotFoundException;
import iss4u.ehr.backoffice.parameterization.prescription.repositories.PhysicalTreatmentRepository;
import iss4u.ehr.backoffice.parameterization.prescription.entities.PhysicalTreatment;
import iss4u.ehr.backoffice.parameterization.prescription.services.PhysicalTreatmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class PhysicalTreatmentImpl implements PhysicalTreatmentService {
    @Autowired
    private PhysicalTreatmentRepository physicalTreatmentRepository;

    public PhysicalTreatment createPhysicalTreatment(PhysicalTreatment physicalTreatment){
        return physicalTreatmentRepository.save(physicalTreatment);
    }
    public List<PhysicalTreatment> getAllPhysicalTreatments(){
        return physicalTreatmentRepository.findAll();
    }
    public PhysicalTreatment updatePhysicalTreatment(@RequestBody PhysicalTreatment physicalTreatment, Integer Id){
        PhysicalTreatment existingPhysicalTreatment = this.physicalTreatmentRepository.findById(Id)
                .orElseThrow(() -> new ResourceNotFoundException("Physical treatment not found with PhysicalTreatment_Key : " + Id));
        existingPhysicalTreatment.setTreatmentName(physicalTreatment.getTreatmentName());
        existingPhysicalTreatment.setTreatmentDescription(physicalTreatment.getTreatmentDescription());
        existingPhysicalTreatment.setDuration(physicalTreatment.getDuration());
        existingPhysicalTreatment.setNotes(physicalTreatment.getNotes());
        return this.physicalTreatmentRepository.save(existingPhysicalTreatment);
    }
    /*public PhysicalTreatment findPhysicalTreatmentByName(String treatmentName ){
        return physicalTreatmentRepository.findPhysicalTreatmentByName(treatmentName);
    }*/
    public PhysicalTreatment findPhysicalTreatmentBytreatmentName(String treatmentName){
        return physicalTreatmentRepository.findPhysicalTreatmentBytreatmentName(treatmentName);
    }

    public ResponseEntity<PhysicalTreatment> deletePhysicalTreatmentById(Integer Id){
        PhysicalTreatment existingPhysicalTreatment = this.physicalTreatmentRepository.findById(Id)
                .orElseThrow(() -> new ResourceNotFoundException("Physical Treatment not found with PhysicalTreatment_Key : "+ Id));
        this.physicalTreatmentRepository.delete(existingPhysicalTreatment);
        return ResponseEntity.ok().build();

    }

   /* public List<PhysicalTreatment>GetTreatmentsByCategoryName(String categoryName, List<PhysicalTreatment> physicalTreatments) {
        List<PhysicalTreatment> physicalTreatmentsSelectedWithCategoryName = new ArrayList<>();
        for (PhysicalTreatment physicalTreatment : physicalTreatments) {
            if (physicalTreatment.getPhysicalTreatmentCategory().getCategoryName() == categoryName) {
                physicalTreatmentsSelectedWithCategoryName.add(physicalTreatment);
            }
        }
        return physicalTreatmentsSelectedWithCategoryName;
    }*/


    // to use after reading categoryName in the front and sending the corresponding id of the selected name
    /*public List<PhysicalTreatment> findTreatmentsByCategoryId(Integer category_id){
        for (PhysicalTreatment)
        //return physicalTreatmentRepository.findTreatmentsByCategoryId(category_id);
    }*/

    /*public  List<PhysicalTreatment> findTreatmentsByCategoryId(List<PhysicalTreatment> physicalTreatments, Integer Id) {
        List<PhysicalTreatment> liste = new ArrayList<>();
        for (PhysicalTreatment physicalTreatment : physicalTreatments) {
            if (physicalTreatment.getPhysicalTreatmentCategory().getPhysicalTreatmentCategory_Key() == Id) {
                liste.add(physicalTreatment);
            }
        }
        return liste;
    }*/
    }



