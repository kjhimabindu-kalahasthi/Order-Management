package com.project.builder;

import org.springframework.beans.factory.annotation.Autowired;

import com.project.dao.OrderRepository;
import com.project.dto.NewOrderItemRequestDTO;
import com.project.dto.OrderItemResponseDTO;
import com.project.dto.OrderResponseDTO;
import com.project.model.OrderItem;

public class OrderItemBuilder {
		
	
	public static OrderItem buildOrderItemFromOrderItemRequestDTO(NewOrderItemRequestDTO newOrderItemRequestDTO) {
		
		return OrderItem.builder()
		.orderItemPrice(newOrderItemRequestDTO.getOrderItemPrice())
		.orderItemQuantity(newOrderItemRequestDTO.getOrderItemQuantity())
		.discount(newOrderItemRequestDTO.getDiscount())
		.build();	
}
	
	public static OrderItemResponseDTO buildOrderItemResponseDTOFromOrderItem(OrderItem orderItem) {
		return OrderItemResponseDTO.builder()
				.orderItemId(orderItem.getOrderItemId())
				.orderItemPrice(orderItem.getOrderItemPrice())
				.orderItemQuantity(orderItem.getOrderItemQuantity())
				.discount(orderItem.getDiscount())
				.itemName(orderItem.getItem().getItemName())
				.itemId(orderItem.getItem().getItemId())
				.build();
	}
	
}