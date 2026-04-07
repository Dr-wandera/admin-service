package com.wanderaTech.admin_service.AdminDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AdminResponse {
    private String Position;
    private String firstName;
    private String lastName;
}
