package com.wanderaTech.admin_service.Controller;

import com.wanderaTech.admin_service.AdminDto.OrderResponse;
import com.wanderaTech.admin_service.AdminDto.UserResponse;
import com.wanderaTech.admin_service.Service.AdminServiceImplementation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.util.List;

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

    @PutMapping("/deactivate-seller")
    public ResponseEntity<String> deactivateSeller(
            @RequestHeader("X-User-Id") String adminId,
            @RequestParam String email){

        adminServiceImplementation.deactivateSellerAccount(email,adminId);

        return ResponseEntity.ok("Seller account deactivated successfully");
    }

    @PutMapping("/activate/account")
    public ResponseEntity<String> activateSeller(
            @RequestHeader("X-User-Id") String adminId,
            @RequestParam String email
    ){
        adminServiceImplementation.activateSellerAccount(adminId,email);
        return ResponseEntity.ok("Seller account activated successfully");
    }

    @GetMapping("/orders/date")
    public ResponseEntity<List<OrderResponse>> getOrdersByDate(
            @RequestParam LocalDate orderDate,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size){

        return ResponseEntity.ok(
                adminServiceImplementation.getOrdersByDate(orderDate, page, size)
        );
    }
}
