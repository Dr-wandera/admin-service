package com.wanderaTech.admin_service.Service;

import com.wanderaTech.admin_service.AdminDto.UserResponse;
import com.wanderaTech.admin_service.Client.CustomerClient;
import com.wanderaTech.admin_service.Client.SellerClient;
import com.wanderaTech.admin_service.Model.Admin;
import com.wanderaTech.admin_service.Repository.AdminRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AdminServiceImplementation  implements AdminServiceInterface{
    private final CustomerClient customerClient;
    private final SellerClient sellerClient;
    private final AdminRepository adminRepository;

    //this method gets all customers  (webclient)
    @Override
    public Flux<UserResponse> getAllCustomers(String adminId, int page, int size) {
        return customerClient.allCustomers(page,size);
    }

    //this return the total number of customer registered (webclient)
    @Override
    public Long getTotalCustomersNumber() {
        return customerClient.getTotalCustomers();
    }

    @Override
    public Mono<String> disActivateSellerAccount(String adminId, boolean active) {
         adminRepository.findByAdminId(adminId)
                .orElseThrow(()->new RuntimeException("Admin not available in server"));

        return sellerClient.disActivateSellerAccount(active);

    }
}
