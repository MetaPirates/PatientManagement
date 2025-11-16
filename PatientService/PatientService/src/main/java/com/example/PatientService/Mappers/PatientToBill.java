package com.example.PatientService.Mappers;

import com.example.PatientService.Models.Bills;
import com.example.PatientService.Models.Patient;

import java.util.Date;

public class PatientToBill {

    public static Bills map(Patient p){
        Bills bill = new Bills();
        bill.setAge(p.getAge());
        bill.setEmail(p.getEmail());
        bill.setName(p.getName());
        bill.setGender(p.getGender());
        bill.setRegistered_date(p.getRegistered_date());
        bill.setAddress(p.getAddress());

        return bill;
    }

}
