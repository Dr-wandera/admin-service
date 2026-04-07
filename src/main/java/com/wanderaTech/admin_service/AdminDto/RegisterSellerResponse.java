package com.wanderaTech.admin_service.AdminDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterSellerResponse {
    private String sellerId;
    private String email;
}
