package com.example.testservice.Repositories;

import com.example.testservice.Models.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


@org.springframework.stereotype.Repository
public interface Repository extends JpaRepository<Patient,Integer> {
    @Query("SELECT p FROM Patient p WHERE p.Id=:id")
    Patient findById(int id);
}
