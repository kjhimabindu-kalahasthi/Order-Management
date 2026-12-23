package com.project.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItemResponseDTO {
	
	private long orderItemId;
	
	private Long itemId;
	
	private String itemName;
	
	private double orderItemPrice;
	
	private double orderItemQuantity;
	
	private int discount;

}
