package com.wanderaTech.admin_service.Service;

import com.wanderaTech.admin_service.AdminDto.OrderResponse;
import com.wanderaTech.admin_service.AdminDto.UserResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.util.List;

public interface AdminServiceInterface {
    Flux<UserResponse> getAllCustomers(String adminId, int page, int size);

    Long getTotalCustomersNumber();

    void deactivateSellerAccount(String email, String adminId);

    void activateSellerAccount(String adminId, String email);

	List<OrderResponse> getOrdersByDate(LocalDate orderDate, int page, int size);
}
