package com.wanderaTech.admin_service.Service;

import com.wanderaTech.admin_service.AdminDto.UserResponse;
import com.wanderaTech.admin_service.Client.CustomerClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
@RequiredArgsConstructor
public class AdminServiceImplementation  implements AdminServiceInterface{
    private final CustomerClient customerClient;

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
}
