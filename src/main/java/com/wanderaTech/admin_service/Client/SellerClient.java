package com.wanderaTech.admin_service.Client;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class SellerClient {

    private final WebClient.Builder webClient;

    //this communicates to seller service to activate seller account
    public Mono<String> disActivateSellerAccount(boolean active) {

        return webClient
                .baseUrl("http://seller-service")
                .build()
                .post()
                .uri("/api/seller/inactivate/account/{email}", email, active)
                .retrieve()
                .bodyToMono(String.class);
    }

    //this communicates to seller service to activate seller account
    public Mono<String> activateSellerAccount(String email,boolean active) {
        return webClient
                .baseUrl("http://seller-service")
                .build()
                .post()
                .uri("/api/seller/activate/account/{email}", email, active)
                .retrieve()
                .bodyToMono(String.class);
    }
}