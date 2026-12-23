package com.project.service.impl;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.builder.OrderBuilder;
import com.project.dao.ItemRepository;
import com.project.dao.OrderRepository;
import com.project.dto.NewOrderItemRequestDTO;
import com.project.dto.NewOrderRequestDTO;
import com.project.dto.OrderResponseDTO;
import com.project.model.Item;
import com.project.model.Order;
import com.project.model.OrderItem;
import com.project.service.OrderService;

@Service
public class OrderServiceImpl implements OrderService{
	
	@Autowired
	ItemRepository itemRepository;
	
	@Autowired
	OrderRepository orderRepository;
	@Override
	public OrderResponseDTO placeOrder(NewOrderRequestDTO newOrderRequestDTO) {
		
		Order order = OrderBuilder.buildOrderFromOrderRequestDTO(newOrderRequestDTO);
		
		List<NewOrderItemRequestDTO> orderItemRequestDTOs = newOrderRequestDTO.getNewOrderItemRequestDTOs();	
		Order savedOrder =orderRepository.save(order);
		
		List<OrderItem> orderItems = order.getOrderItems();
		
		for(int i =0; i < orderItemRequestDTOs.size(); i++) {
			
			Long itemId = orderItemRequestDTOs.get(i).getItemId();
			Item item = itemRepository.findById(itemId).get();
			
			OrderItem orderItem = orderItems.get(i);
			
			orderItem.setItem(item);
			orderItem.setOrder(savedOrder);

		}
		
		OrderResponseDTO orderResponseDTO = OrderBuilder.buildOrderResponseDTOfromOrder(savedOrder);
		
		return orderResponseDTO;
	
	}

}
 