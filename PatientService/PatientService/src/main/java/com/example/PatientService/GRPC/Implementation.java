package com.example.PatientService.GRPC;

import com.example.PatientService.DTO.BillReqDTO;
import com.example.PatientService.DTO.BillResDTO;
import com.example.PatientService.Models.Patient;
import com.example.PatientService.Repositories.Repository;
import com.example.PatientService.Service.PatientServices;

import com.google.protobuf.Timestamp;
import com.patient.service.BillingReq;
import com.patient.service.BillingRes;
import com.patient.service.BillingServiceGrpc;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.client.inject.GrpcClient;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.datetime.DateFormatter;
import org.springframework.stereotype.Service;

import java.util.Date;


@Service
public class Implementation {

    @GrpcClient("patientclient")
    private final BillingServiceGrpc.BillingServiceBlockingStub blockingStub;
    private final Repository patientRepo;


    public Implementation(BillingServiceGrpc.BillingServiceBlockingStub blockingStub, Repository patientRepo) {
        this.blockingStub = blockingStub;
        this.patientRepo = patientRepo;
    }


    public BillResDTO createBill(int id) throws NullPointerException{
        var p=patientRepo.findById(id);
        BillingReq req=BillingReq.newBuilder()
                .setId(id)
                .setTreatment(p.getMedication())
                .build();

        if(req.getTreatment()==null){
            throw new NullPointerException();
        }

        BillingRes billres= blockingStub.createBillingAcc(req);
        BillResDTO resdto= new BillResDTO();
        resdto.setMedication(p.getMedication());
        resdto.setCost(billres.getCost());
        resdto.setBillgendate(new Date());
        resdto.setPatientId(p.getId());
        resdto.setAddress(p.getAddress());
        resdto.setEmail(p.getEmail());
        resdto.setGender(p.getGender());
        resdto.setAge(p.getAge());
        resdto.setName(p.getName());
        resdto.setRegistered_date(p.getRegistered_date());
        return resdto;
    }

}
