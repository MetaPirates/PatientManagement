package com.example.PatientService.Service;

import com.example.PatientService.DTO.BillReqDTO;
import com.example.PatientService.DTO.BillResDTO;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;


public interface BillServices{

    BillResDTO updateBill(int id, BillReqDTO billdto);
    BillResDTO getBill(int id);
    BillResDTO createBill(int id);
    BillResDTO deleteBill(int id);
}
