package com.wanderaTech.admin_service.Client;

import com.wanderaTech.admin_service.AdminDto.OrderResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderClient {

	private final WebClient.Builder webClient;

	//this return all order in order service
	public List<OrderResponse> getOrdersByDate(
			LocalDate orderDate,
			int page,
			int size){

		return webClient
				.baseUrl("http://order-service")
				.build()
				.get()
				.uri(uriBuilder -> uriBuilder
						.path("/api/v1/orders/getOrdersByDate")
						.queryParam("date", orderDate)
						.queryParam("page", page)
						.queryParam("size", size)
						.build())
				.retrieve()
				.bodyToFlux(OrderResponse.class)
				.collectList()
				.block();
	}

}
