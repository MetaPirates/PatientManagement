package com.example.PatientService.Service;

import com.example.PatientService.DTO.BillReqDTO;
import com.example.PatientService.DTO.BillResDTO;
import com.example.PatientService.GRPC.Implementation;
import com.example.PatientService.Mappers.BillMapper;
import com.example.PatientService.Mappers.PatientMapper;
import com.example.PatientService.Models.Bills;
import com.example.PatientService.Models.Patient;
import com.example.PatientService.Repositories.BillCrudRepository;
import com.example.PatientService.Repositories.Repository;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class BillServiceImpl implements BillServices{

    private final BillCrudRepository billCrud;
    private final Implementation grpc;


    public BillServiceImpl(BillCrudRepository billCrud, Implementation grpc) {
        this.billCrud = billCrud;
        this.grpc = grpc;


    }


    public BillResDTO updateBill(int id, BillReqDTO billReqDTO) {
        Bills bill = billCrud.findById(id).get();

        if(Objects.nonNull(billReqDTO.getCost())){
            bill.setCost(billReqDTO.getCost());
        }

        return BillMapper.toDTO(billCrud.save(bill));
    }

    @Override
    public BillResDTO getBill(int id) {
        return BillMapper.toDTO(billCrud.findById(id).get());
    }

    @Override
    public BillResDTO createBill(int id){

        var res = grpc.createBill(id);
        Bills bill = new Bills();
        bill.setPatientId(res.getPatientId());
        bill.setAddress(res.getAddress());
        bill.setEmail(res.getEmail());
        bill.setGender(res.getGender());
        bill.setAge(res.getAge());
        bill.setName(res.getName());
        bill.setBillgendate(res.getBillgendate());
        bill.setCost(res.getCost());
        bill.setRegistered_date(res.getRegistered_date());
        bill.setMedication(res.getMedication());
        Bills bill2 = billCrud.save(bill);
        BillResDTO billresponse = BillMapper.toDTO(bill2);
        return billresponse;
    }


    public BillResDTO deleteBill(int id) {
        BillResDTO dto= BillMapper.toDTO(billCrud.getById(id));
        billCrud.deleteById(id);
        return dto;
    }


}
