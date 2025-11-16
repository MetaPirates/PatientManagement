package com.example.PatientService.Repositories;

import com.example.PatientService.Models.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@org.springframework.stereotype.Repository
public interface Repository extends JpaRepository<Patient,Integer> {

    //Fetch patient
    @Query("SELECT p FROM Patient p WHERE p.Id=:id")
    Patient findById(int id);



    @Query("SELECT u FROM Patient u")
    List<Patient> findAllPatients();



}
