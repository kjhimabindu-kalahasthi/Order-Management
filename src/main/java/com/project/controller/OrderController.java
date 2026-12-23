package com.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.dto.NewOrderRequestDTO;
import com.project.dto.OrderResponseDTO;
import com.project.service.OrderService;


@RestController
@RequestMapping("/orders")
public class OrderController {
	
	@Autowired
	OrderService orderService;
	
	@PostMapping("/placeorder")
	public OrderResponseDTO placeOrder(@RequestBody NewOrderRequestDTO orderRequestDTO) {
		return orderService.placeOrder(orderRequestDTO);
	}
}