package iss4u.ehr.backoffice.parameterization.medical_record.controllers;

import iss4u.ehr.backoffice.parameterization.human_resources.entities.Patient;
import iss4u.ehr.backoffice.parameterization.human_resources.services.PatientService;

import iss4u.ehr.backoffice.parameterization.medical_record.entities.RecordRequestDTO;
import iss4u.ehr.backoffice.parameterization.medical_record.entities.Records;
import iss4u.ehr.backoffice.parameterization.medical_record.services.RecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/records")
public class RecordController {
    @Autowired
    private RecordService recordService;
    private PatientService patientService;


    @GetMapping
    public ResponseEntity<List<RecordRequestDTO>> getAllRecords() {
        List<RecordRequestDTO> records = recordService.getAllRecords();
        return ResponseEntity.ok(records);
    }

    @PostMapping // Handle POST requests to /records
    public ResponseEntity<Records> createRecord(@RequestParam("patientId") Integer patientId, @RequestBody RecordRequestDTO recordData) {
        try {
            Records createdRecord = recordService.createRecord(patientId, recordData);
            return new ResponseEntity<>(createdRecord, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<Records>( HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
