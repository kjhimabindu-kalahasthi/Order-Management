package com.project.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ItemResponseDTO {
	
	private Long itemId;
	
	private String itemName;
	
	private String category;
	
	private double price;
	
	private String brand;
	
	private int quantity;
	
	private int discount;
	
	private double rating;

}
