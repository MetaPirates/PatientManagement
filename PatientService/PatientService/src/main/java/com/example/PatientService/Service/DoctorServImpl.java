package com.example.PatientService.Service;

import com.example.PatientService.DTO.PatientReqDTO;
import com.example.PatientService.DTO.PatientResDTO;
import com.example.PatientService.Mappers.PatientMapper;
import com.example.PatientService.Models.Patient;
import com.example.PatientService.Repositories.Repository;
import org.springframework.stereotype.Service;

@Service
public class DoctorServImpl implements DoctorServices{
    private final Repository patientCrudrepo;

    public DoctorServImpl(Repository patientCrudrepo) {
        this.patientCrudrepo = patientCrudrepo;
    }

    @Override
    public PatientResDTO addTreatment(int id,String medication) {
        Patient patient = patientCrudrepo.findById(id);
        patient.setMedication(medication);
        return PatientMapper.toDTO(patientCrudrepo.save(patient));

    }
}
