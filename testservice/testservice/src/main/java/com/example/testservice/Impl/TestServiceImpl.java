package com.example.testservice.Impl;

import com.example.testservice.Models.Patient;
import com.example.testservice.Repositories.Repository;
import com.test.service.PatientReq;
import com.test.service.PatientRes;
import io.grpc.stub.StreamObserver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.grpc.server.service.GrpcService;

@GrpcService
public class TestServiceImpl extends com.test.service.callGrpc.callImplBase {

    @Autowired
    private Repository repo;

    @Override
    public void getPat(PatientReq request, StreamObserver<PatientRes> responseObserver) {
        Patient patient = repo.findById(request.getId());
        PatientRes response = PatientRes.newBuilder().setId(patient.getId())
                .setAge(patient.getAge())
                .setName(patient.getName())
                .setEmail(patient.getEmail())
                .build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
