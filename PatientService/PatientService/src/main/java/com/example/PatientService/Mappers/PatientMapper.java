package com.example.PatientService.Mappers;

import com.example.PatientService.DTO.PatientReqDTO;
import com.example.PatientService.DTO.PatientResDTO;
import com.example.PatientService.Models.Patient;

public class PatientMapper {

    public static PatientResDTO toDTO(Patient pdto){
        PatientResDTO patientdto= new PatientResDTO();
        patientdto.setAge(pdto.getAge());
        patientdto.setEmail(pdto.getEmail());
        patientdto.setName(pdto.getName());
        return patientdto;
    }

    public static Patient toModel(PatientReqDTO reqDTO){
        Patient patient = new Patient();
        patient.setName(reqDTO.getName());
        patient.setEmail(reqDTO.getEmail());
        patient.setAge(reqDTO.getAge());
        patient.setAddress(reqDTO.getAddress());
        patient.setGender(reqDTO.getGender());
        return patient;
    }
}
