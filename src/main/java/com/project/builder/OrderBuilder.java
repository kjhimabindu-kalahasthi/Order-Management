package com.project.builder;

import java.time.LocalDate;

import com.project.dto.NewOrderItemRequestDTO;
import com.project.dto.NewOrderRequestDTO;
import com.project.dto.OrderItemResponseDTO;
import com.project.dto.OrderResponseDTO;
import com.project.dto.OrderStatus;
import com.project.model.Order;
import com.project.model.OrderItem;

import java.util.ArrayList;
import java.util.List;
public class OrderBuilder {
	public static Order buildOrderFromOrderRequestDTO(NewOrderRequestDTO orderRequestDTO) {
		
		List<NewOrderItemRequestDTO> orderItemRequestDTOs = orderRequestDTO.getNewOrderItemRequestDTOs();
		
		List<OrderItem> orderItems = new ArrayList<OrderItem>();
		
		for(NewOrderItemRequestDTO orderItemRequestDTO : orderItemRequestDTOs ) {
		
			OrderItem items = OrderItemBuilder.buildOrderItemFromOrderItemRequestDTO(orderItemRequestDTO);
			
			orderItems.add(items);
		}
		
		return Order.builder().name(orderRequestDTO.getName())
		.numberOfItems(orderRequestDTO.getNumberOfItems())
		.totalPrice(orderRequestDTO.getTotalPrice())
		.dateOfOrder(LocalDate.now())
		.orderStatus(OrderStatus.PLACED)
		.orderItems(orderItems)
		.build();
	}
	
	
	public static OrderResponseDTO buildOrderResponseDTOfromOrder(Order order) {
		
		List<OrderItem> orderItems = order.getOrderItems();
		
		List<OrderItemResponseDTO> orderItemResponseDTOList = new ArrayList<OrderItemResponseDTO>();
		
		for(OrderItem orderItem : orderItems) {
			OrderItemResponseDTO orderItemResponseDTO = OrderItemBuilder.buildOrderItemResponseDTOFromOrderItem(orderItem);
			orderItemResponseDTOList.add(orderItemResponseDTO);
		}
	
		return OrderResponseDTO.builder()
				.orderId(order.getOrderId())
				.name(order.getName())
				.numberOfItems(order.getNumberOfItems())
				.totalPrice(order.getTotalPrice())
				.orderStatus(OrderStatus.PLACED)
				.dateOfOrder(order.getDateOfOrder())
				.orderItemResponseDTO(orderItemResponseDTOList)
				.build();
	}
	
}
