package com.wanderaTech.admin_service.Client;

import com.wanderaTech.admin_service.AdminDto.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

@Service
@RequiredArgsConstructor
public class CustomerClient {
    private final WebClient.Builder webClient;

    public Flux<UserResponse> allCustomers(int page, int size) {
        return webClient
                .baseUrl("http://auth-service")
                .build()
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/v1/auth/customers")
                        .queryParam("page", page)
                        .queryParam("size", size)
                        .build())
                .retrieve()
                .onStatus(HttpStatusCode::isError, response ->
                        response.bodyToMono(String.class)
                                .map(error -> new RuntimeException(
                                        "Customer Service Error: " + error))
                )
                .bodyToFlux(UserResponse.class);
    }
    // Get total customers
    public Long getTotalCustomers() {

        return webClient
                .baseUrl("http://auth-service")
                .build()
                .get()
                .uri( "/api/v1/auth/totalcustomers")
                .retrieve()
                .bodyToMono(Long.class)
                .block();
    }

}
