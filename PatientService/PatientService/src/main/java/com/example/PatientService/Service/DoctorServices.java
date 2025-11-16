package com.example.PatientService.Service;

import com.example.PatientService.DTO.PatientReqDTO;
import com.example.PatientService.DTO.PatientResDTO;

public interface DoctorServices {

    PatientResDTO addTreatment(int id,String treatment);
}
