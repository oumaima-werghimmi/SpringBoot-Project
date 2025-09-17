package iss4u.ehr.backoffice.parameterization.medical_record.services.implementation;

import iss4u.ehr.backoffice.parameterization.medical_record.entities.RecordRequestDTO;
import iss4u.ehr.backoffice.parameterization.medical_record.entities.Records;
import iss4u.ehr.backoffice.parameterization.medical_record.repositories.RecordRepository;
import iss4u.ehr.backoffice.parameterization.medical_record.services.RecordService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RecordServiceImpl implements RecordService {
    private final RecordRepository recordRepository;

    public RecordServiceImpl(RecordRepository recordRepository) {
        this.recordRepository = recordRepository;
    }

    @Override
    public  Records saveRecord(Records record) {
        // Implement logic to save the record, including the patient ID
        // ...
        return recordRepository.save(record);
    }


@Override
    public List<RecordRequestDTO> getAllRecords() {
        List<Records> records = recordRepository.findAll();
        List<RecordRequestDTO> recordDTOs = new ArrayList<>();
        return recordDTOs;
    }

    @Override
    public Records createRecord(Integer patientId, RecordRequestDTO recordData) {
        // Validate and process recordData as needed

        // Create a new Record entity and set its properties
        Records record = new Records();
        record.setPatientId(patientId);
        record.setCreationDateTime(recordData.getCreationDateTime());

        // Set other properties based on recordData

        // Save the record to the database
        recordRepository.save(record);

        // Return the created record
        return record;
    }

}
