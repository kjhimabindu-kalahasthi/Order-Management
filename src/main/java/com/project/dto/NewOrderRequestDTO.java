package com.project.dto;


import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NewOrderRequestDTO {
	
	private String name;
	
	private int numberOfItems;
	
	private double totalPrice;
	
	private List<NewOrderItemRequestDTO> newOrderItemRequestDTOs;
}
