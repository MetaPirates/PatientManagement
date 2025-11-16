package com.example.PatientService.Controllers;

import com.example.PatientService.DTO.BillReqDTO;
import com.example.PatientService.DTO.BillResDTO;
import com.example.PatientService.DTO.PatientReqDTO;
import com.example.PatientService.DTO.PatientResDTO;

import com.example.PatientService.Service.BillServices;
import com.example.PatientService.Service.PatientServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patient")
public class PatientController {

    @Autowired
    private PatientServices patientServices;

    @GetMapping("/getbyid")
    public PatientResDTO getPat(@RequestParam("id") int id){
        return patientServices.getPatient(id);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<PatientResDTO>> getAllPat() {
        return ResponseEntity.ok(patientServices.getAllPatients());
    }

    @PostMapping("/addpat")
    public PatientResDTO addP(@RequestBody PatientReqDTO p){
        return patientServices.addPatient(p);
    }


    @GetMapping("/test")
    public String testMethod(){
        return "gatewayWorking";
    }

    @PutMapping("/update")
    public PatientResDTO updateP(@RequestParam("id") int id,
                           @RequestBody PatientReqDTO patienttoUpdt){
        return patientServices.updatePatient(id,patienttoUpdt);

    }
    @DeleteMapping("/delete")
    public PatientResDTO deletePat(@Param("id") int id){
        return patientServices.deletePatient(id);
    }

}
