package iss4u.ehr.backoffice.parameterization.medical_record.services;

import iss4u.ehr.backoffice.parameterization.medical_record.entities.RecordRequestDTO;
import iss4u.ehr.backoffice.parameterization.medical_record.entities.Records;

import java.util.List;

public interface RecordService {
    Records saveRecord(Records records);


    List<RecordRequestDTO> getAllRecords();

    Records createRecord(Integer patientId, RecordRequestDTO recordData);
}
