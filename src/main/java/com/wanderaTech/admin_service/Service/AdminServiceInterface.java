package com.wanderaTech.admin_service.Service;

import com.wanderaTech.admin_service.AdminDto.UserResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface AdminServiceInterface {
    Flux<UserResponse> getAllCustomers(String adminId, int page, int size);

    Long getTotalCustomersNumber();

    Mono<String> disActivateSellerAccount(String adminId, boolean active);
}
