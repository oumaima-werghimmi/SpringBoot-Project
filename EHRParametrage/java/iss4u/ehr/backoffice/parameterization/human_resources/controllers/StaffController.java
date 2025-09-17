package iss4u.ehr.backoffice.parameterization.human_resources.controllers;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import iss4u.ehr.backoffice.parameterization.human_resources.entities.StaffPassword;
import iss4u.ehr.backoffice.parameterization.human_resources.entities.Staff.Staff;
import iss4u.ehr.backoffice.parameterization.medical_record.services.implementation.AllergyServiceImpl;


@RestController
@RequestMapping("/api/staff")
public class StaffController {

    //autowired permet d'injecter service dans controller
    @Autowired
    private AllergyServiceImpl staffService;

    // create staff
    @PostMapping("/createStaff")
    public Staff createStaff(@RequestBody Staff staff) {
    return staffService.createStaff(staff);

    }
    //createStaffPsw
    @PostMapping("/{staffId}/password")
    public ResponseEntity<StaffPassword> createStaffPassword(
            @PathVariable Long staffId, @RequestBody StaffPassword password) {
        Optional<Staff> staff = staffService.getStaffById(staffId);
        if (staff.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        StaffPassword savedPassword = staffService.createStaffPassword(staff, password);
        return ResponseEntity.ok(savedPassword);
    }

    //update staff
    @PutMapping("/update/{id}")
   /* public Staff updateStaff(@RequestBody Staff staff, @PathVariable(value = "id") Integer staffKey){

        return this.staffService.updateStaff(staff,staffKey);
    }*/
    public  Staff updateStaff(@PathVariable (value = "id") Long staffKey, @RequestBody Staff updatedStaff) {

            Staff updated = staffService.updateStaff(staffKey, updatedStaff);
            return this.staffService.updateStaff( staffKey,updatedStaff);

    }


    // delete staff by id
    @DeleteMapping("/delete/{id}")
    /*public ResponseEntity<Staff> deleteStaff(@PathVariable(value = "id") Integer staffKey){
        return this.staffService.deleteStaff(staffKey);
    }*/
    public ResponseEntity<HttpStatus> deleteStaff(@PathVariable(value = "id") Long staffKey) {
        Optional<Staff> existingStaff = staffService.getStaffById(staffKey);
        if (existingStaff.isPresent()) {
            staffService.deleteStaff(staffKey);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    // get all staffs
    @GetMapping("/listStaffs")
    public List<Staff> getAllStaffs(){

        return this.staffService.getAllStaffs();
    }

    //get staff by id
    @GetMapping("/getStaff/{id}")
   /* public Staff getStaffById(@PathVariable (value = "id") Long staffKey){
        return this.staffService.getStaffById(staffKey);
    }*/
    public ResponseEntity<Staff> getStaffById(@PathVariable("id") Long staffKey) {
        Optional<Staff> staff = staffService.getStaffById(staffKey);
        return staff.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    //Search
    @GetMapping("/firstName/{firstName}")
    public List<Staff> findStaffByFirstName(@PathVariable(value = "firstName") String firstName) {
        return staffService.findStaffByFirstName(firstName);

    }



}
