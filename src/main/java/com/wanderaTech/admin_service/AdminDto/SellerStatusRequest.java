package com.wanderaTech.admin_service.AdminDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SellerStatusRequest {
	private String email;
	private boolean active;
}
