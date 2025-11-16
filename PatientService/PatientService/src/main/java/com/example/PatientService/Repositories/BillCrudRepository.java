package com.example.PatientService.Repositories;

import com.example.PatientService.Models.Bills;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BillCrudRepository  extends JpaRepository<Bills,Integer> {
}
