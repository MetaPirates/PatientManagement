package com.example.PatientService.Service;

import com.example.PatientService.DTO.PatientReqDTO;
import com.example.PatientService.DTO.PatientResDTO;
import com.example.PatientService.Mappers.PatientMapper;
import com.example.PatientService.Mappers.PatientToBill;
import com.example.PatientService.Models.Bills;
import com.example.PatientService.Models.Patient;
import com.example.PatientService.Repositories.BillCrudRepository;
import com.example.PatientService.Repositories.Repository;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Objects;

@Service
public class PatientServImpl implements PatientServices {

    private final Repository crudRepo;

    public PatientServImpl(Repository crudRepo, BillCrudRepository billCrudRepository) {
        this.crudRepo = crudRepo;
        this.billCrudRepository = billCrudRepository;
    }
    private final BillCrudRepository billCrudRepository;


    //add patient
    @Override
    public PatientResDTO addPatient(PatientReqDTO patient) {
        Patient patToAdd = PatientMapper.toModel(patient);
        patToAdd.setRegistered_date(new Date());
        Patient p=crudRepo.save(patToAdd);
        Bills bill=PatientToBill.map(patToAdd);
        bill.setPatientId(p.getId());
        bill = billCrudRepository.save(bill);
        return PatientMapper.toDTO(p);
    }

    //get patient
    @Override
    public PatientResDTO getPatient(int id) {
         return PatientMapper.toDTO(crudRepo.findById(id));
    }

    //get all patients
    public List<PatientResDTO> getAllPatients(){
        List<Patient> allPat= crudRepo.findAllPatients();
        return allPat.stream().map(PatientMapper::toDTO).toList();

    }

    //update patient
    @Override
    public PatientResDTO updatePatient(int id, PatientReqDTO pat) {
        Patient patient=crudRepo.findById(id);

        if(Objects.nonNull(pat.getName())){
            patient.setName(pat.getName());
        }
        if(Objects.nonNull(pat.getAge())){
            patient.setAge(pat.getAge());
        }
        if(Objects.nonNull(pat.getEmail())){
            patient.setEmail(pat.getEmail());
        }
        return PatientMapper.toDTO(crudRepo.save(patient));
    }


    //delete patient
    @Override
    public PatientResDTO deletePatient(int id) {
       Patient deletedPatient= crudRepo.findById(id);
        crudRepo.deleteById(id);
        return PatientMapper.toDTO(deletedPatient);
    }


}
