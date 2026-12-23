package com.project.service;

import com.project.dto.NewOrderRequestDTO;
import com.project.dto.OrderResponseDTO;

public interface OrderService {
	
	public OrderResponseDTO placeOrder(NewOrderRequestDTO newOrderRequestDTO);
		
	
}
