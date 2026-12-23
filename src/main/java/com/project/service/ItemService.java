package com.project.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.project.dto.ItemResponseDTO;

public interface ItemService {
	
	public List<ItemResponseDTO> getALLItems();
	

}
