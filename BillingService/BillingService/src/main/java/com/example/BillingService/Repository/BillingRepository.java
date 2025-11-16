package com.example.BillingService.Repository;

import com.example.BillingService.Models.Medicine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface BillingRepository extends JpaRepository<Medicine,Integer> {


    public Medicine findByMedicine(String medicine);
}
