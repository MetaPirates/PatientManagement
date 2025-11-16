package com.example.PatientService.Service;


import com.example.PatientService.DTO.PatientReqDTO;
import com.example.PatientService.DTO.PatientResDTO;
import com.example.PatientService.Models.Patient;
import org.springframework.stereotype.Service;

import java.util.List;


public interface PatientServices {

    //CRUD Operations

    PatientResDTO addPatient(PatientReqDTO patient);

    PatientResDTO getPatient(int id);

    PatientResDTO updatePatient(int id,PatientReqDTO patient);

    PatientResDTO deletePatient(int id);

    List<PatientResDTO> getAllPatients();


}
