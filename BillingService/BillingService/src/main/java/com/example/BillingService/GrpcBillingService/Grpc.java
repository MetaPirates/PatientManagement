package com.example.BillingService.GrpcBillingService;



import com.example.BillingService.Repository.BillingRepository;
import com.patient.service.BillingReq;
import com.patient.service.BillingRes;
import com.patient.service.BillingServiceGrpc;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import org.springframework.stereotype.Service;

@GrpcService
public class Grpc extends BillingServiceGrpc.BillingServiceImplBase {
    private final BillingRepository repo;

    public Grpc(BillingRepository repo) {
        this.repo = repo;
    }

    @Override
    public void createBillingAcc(BillingReq request, StreamObserver<BillingRes> responseObserver) {
        var cost= repo.findByMedicine(request.getTreatment().toLowerCase()).getCost();
        BillingRes res=BillingRes.newBuilder().setId(request.getId())
                .setTreatment(request.getTreatment())
                .setCost(cost).build();
        responseObserver.onNext(res);
        responseObserver.onCompleted();
    }
}
