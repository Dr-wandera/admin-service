package com.wanderaTech.admin_service.Controller;

import com.wanderaTech.admin_service.AdminDto.UserResponse;
import com.wanderaTech.admin_service.Service.AdminServiceImplementation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/admin")
public class AdminController {
    private final AdminServiceImplementation adminServiceImplementation;

    //  Get customers
    @GetMapping("/customers")
    public Flux<UserResponse> getAllCustomers(
            @RequestHeader("X-User-Id") String adminId,
            @RequestParam int page,
            @RequestParam int size) {

        return adminServiceImplementation.getAllCustomers(adminId,page, size);
    }

    //  Get total count
    @GetMapping("/totalcustomer")
    public Long getTotalCustomers() {
        return adminServiceImplementation.getTotalCustomersNumber();
    }

    @PostMapping("/disActivate/SellerAccont/")
    public Mono<String> disActivateSellerAccount(
            @RequestHeader("X-User-Id") String adminId,
            @RequestBody boolean active
    ){
        return adminServiceImplementation.disActivateSellerAccount(adminId,active);
    }
}
