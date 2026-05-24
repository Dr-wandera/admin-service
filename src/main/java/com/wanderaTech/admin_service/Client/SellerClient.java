package com.wanderaTech.admin_service.Client;

import com.wanderaTech.admin_service.AdminDto.SellerStatusRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@RequiredArgsConstructor
public class SellerClient {

    private final WebClient.Builder webClient;

    //this communicates to seller service to activate seller account
    public void disActivateSellerAccount(String email, boolean active) {
        SellerStatusRequest request = new SellerStatusRequest(email, active);

         webClient
                .baseUrl("http://seller-service")
                .build()
                .put()
                .uri("/api/seller/diactivate/account/{email}")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(void.class);

    }

    // communication that communicate to seller service (webclient)
    public void activateSellerAccount(String email, boolean active) {
        SellerStatusRequest request = new SellerStatusRequest(email, active);

        webClient
                .baseUrl("http://seller-service")
                .build()
                .put()
                .uri("/api/seller/activate/account")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(void.class);

    }

}