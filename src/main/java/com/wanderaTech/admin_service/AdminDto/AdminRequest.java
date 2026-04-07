package com.wanderaTech.admin_service.AdminDto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AdminRequest {
    @NotBlank(message = "position required")
    private String Position;
    private String firstName;
    private String lastName;
    @Email
    @NotBlank(message = "email required")
    private String email;
}
