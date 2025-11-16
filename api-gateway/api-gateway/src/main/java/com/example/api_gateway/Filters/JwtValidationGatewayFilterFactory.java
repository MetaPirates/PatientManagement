package com.example.api_gateway.Filters;

import ch.qos.logback.core.net.server.Client;
import com.example.api_gateway.Util.JWTUtil;
import io.jsonwebtoken.Jwt;
import io.jsonwebtoken.Jwts;
import io.netty.channel.ChannelOption;
import io.netty.handler.timeout.ReadTimeoutHandler;
import io.netty.handler.timeout.WriteTimeoutHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.*;

import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.ClientResponse;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import reactor.netty.http.client.HttpClient;

import java.time.Duration;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Component
public class JwtValidationGatewayFilterFactory extends AbstractGatewayFilterFactory<JwtValidationGatewayFilterFactory.Config> {



    public JwtValidationGatewayFilterFactory(){
        super(Config.class);
    }
    HttpClient httpClient = HttpClient.create()
            // Connection timeout (TCP handshake)
            .option(ChannelOption.CONNECT_TIMEOUT_MILLIS, 5000)
            // Response timeout (overall request duration)
            .responseTimeout(Duration.ofSeconds(5))
            // Read/Write timeout handlers
            .doOnConnected(conn ->
                    conn.addHandlerLast(new ReadTimeoutHandler(5))   // 5s read timeout
                            .addHandlerLast(new WriteTimeoutHandler(5))  // 5s write timeout
            );

    WebClient client = WebClient.builder()
            .clientConnector(new ReactorClientHttpConnector(httpClient))
            .baseUrl("http://localhost:9004/auth/")
            .defaultHeader("Authorization")

            .build();

    public static class Config{
        private String role;
        public String getRole(){
            return this.role;
        }
        public void setRole(String role){
            this.role=role;
        }
    }


@Autowired
private JWTUtil jwtUtil;

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            String token = exchange.getRequest().getHeaders()
                    .get(HttpHeaders.AUTHORIZATION)
                    .get(0);

            return client.post()
                    .uri("/validate")
                    .header(HttpHeaders.AUTHORIZATION,token)
                    .exchangeToMono(clientResponse -> {

                        if(clientResponse.statusCode().equals(HttpStatus.OK)){
                            if(jwtUtil.hasRole(token,config.getRole())){
                                //System.out.println("------------run");
                                return chain.filter(exchange);
                            }
                            else{
                                return Mono.error(new RuntimeException("Unauthorized for this role"));
                            }

                        }
                        else{
                            return Mono.error(new RuntimeException("Invlid Token"));
                        }
                    });
        };
    }

    @Override
    public List<String> shortcutFieldOrder() {
        return Collections.singletonList("role");
    }
}
