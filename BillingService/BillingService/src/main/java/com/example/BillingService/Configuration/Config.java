package com.example.BillingService.Configuration;

import io.grpc.BindableService;
import io.grpc.protobuf.services.ProtoReflectionService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Config {
    @Bean
    public BindableService service(){
        return ProtoReflectionService.newInstance();
    }
}
