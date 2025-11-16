package com.example.PatientService.Controllers;

import com.example.PatientService.DTO.PatientResDTO;
import com.example.PatientService.Service.DoctorServices;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/doc")
public class DocController {

    private final DoctorServices doctorServices;

    public DocController(DoctorServices doctorServices) {
        this.doctorServices = doctorServices;
    }

    @PostMapping("/addtreatment")
    public PatientResDTO addtreat(@Param("id") int id,
                                  @Param("treatment") String treatment){
       return doctorServices.addTreatment(id,treatment);
    }
}
