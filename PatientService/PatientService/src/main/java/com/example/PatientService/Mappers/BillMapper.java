package com.example.PatientService.Mappers;

import com.example.PatientService.DTO.BillReqDTO;
import com.example.PatientService.DTO.BillResDTO;
import com.example.PatientService.DTO.PatientReqDTO;
import com.example.PatientService.DTO.PatientResDTO;
import com.example.PatientService.Models.Bills;
import com.example.PatientService.Models.Patient;

public class BillMapper {
    public static BillResDTO toDTO(Bills billdto){
        BillResDTO billresdto= new BillResDTO();
        billresdto.setAge(billdto.getAge());
        billresdto.setEmail(billdto.getEmail());
        billresdto.setName(billdto.getName());
        billresdto.setAddress(billdto.getAddress());
        billresdto.setCost(billdto.getCost());
        billresdto.setMedication(billdto.getMedication());
        billresdto.setGender(billdto.getGender());
        return billresdto;
    }

    public static Bills toModel(BillReqDTO reqDTO){
        Bills bill = new Bills();
        bill.setGender(reqDTO.getGender());
        bill.setName(reqDTO.getName());
        bill.setAddress(reqDTO.getAddress());
        bill.setEmail(reqDTO.getEmail());
        bill.setRegistered_date(reqDTO.getRegistered_date());
        bill.setAge(reqDTO.getAge());
        bill.setMedication(reqDTO.getMedication());
        return bill;
    }
}
