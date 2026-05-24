package com.wanderaTech.admin_service.Service;

import com.wanderaTech.admin_service.AdminDto.OrderResponse;
import com.wanderaTech.admin_service.AdminDto.UserResponse;
import com.wanderaTech.admin_service.Client.CustomerClient;
import com.wanderaTech.admin_service.Client.OrderClient;
import com.wanderaTech.admin_service.Client.SellerClient;
import com.wanderaTech.admin_service.Model.Admin;
import com.wanderaTech.admin_service.Repository.AdminRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AdminServiceImplementation  implements AdminServiceInterface{
    private final CustomerClient customerClient;
    private final SellerClient sellerClient;
    private final OrderClient orderClient;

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

    //this method deactivate seller account (webclient)
    @Override
    public void deactivateSellerAccount(String email, String adminId) {
        sellerClient.disActivateSellerAccount(email,false);
    }

    //Activate seller account
    @Override
    public void activateSellerAccount(String adminId, String email) {
        sellerClient.activateSellerAccount(email,true);
    }

    //method that gets orders for order service
    @Override
    public List<OrderResponse> getOrdersByDate(LocalDate orderDate, int page, int size) {
       return orderClient.getOrdersByDate(orderDate,page,size);

    }

}
