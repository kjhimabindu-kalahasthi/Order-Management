package com.project.dto;

import java.time.LocalDate;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponseDTO {
	
	private long orderId;
	
	private String name;
	
	private LocalDate dateOfOrder;
	
	private int numberOfItems;
	
	private double totalPrice;
	
	private OrderStatus orderStatus;
	
	private List<OrderItemResponseDTO> orderItemResponseDTO;

}
