package com.example.PatientService.Configuration;

import com.patient.service.BillingServiceGrpc;
import io.grpc.BindableService;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.protobuf.services.ProtoReflectionService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;


@Configuration
@ComponentScan(basePackages = {"com/example/PatientService/Controllers","com/example/PatientService/Service","com/patient/service"})
public class Config {
    @Bean
        public ManagedChannel billingChannel() {
            return ManagedChannelBuilder.forAddress("localhost", 9002)
                    .usePlaintext()
                    .build();
        }

        @Bean
        public BillingServiceGrpc.BillingServiceBlockingStub billingServiceStub(ManagedChannel billingChannel) {
            return BillingServiceGrpc.newBlockingStub(billingChannel);
        }
    }



