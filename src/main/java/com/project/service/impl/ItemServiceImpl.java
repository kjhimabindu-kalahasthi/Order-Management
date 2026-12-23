package com.project.service.impl;

import java.util.ArrayList;
import java.util.List;


import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.project.dao.ItemRepository;
import com.project.dto.AddItemRequestDTO;
import com.project.dto.ItemRequestDTO;
import com.project.dto.ItemResponseDTO;
import com.project.model.Item;
import com.project.service.ItemService;

@Service
public class ItemServiceImpl implements ItemService {
	
	
	@Autowired
	ItemRepository itemRepository;


	
	public ItemResponseDTO addItemService(AddItemRequestDTO itemRequestDTO) {
		Item item = new Item();
	
		item.setItemName(itemRequestDTO.getItemName());
		item.setCategory(itemRequestDTO.getCategory());
		item.setBrand(itemRequestDTO.getBrand());
		item.setPrice(itemRequestDTO.getPrice());
		item.setQuantity(itemRequestDTO.getQuantity());
		item.setDiscount(itemRequestDTO.getDiscount());
		item.setRating(0);
		
		Item savedItem = itemRepository.save(item);
		
		ItemResponseDTO savedItemResponseDTO = new ItemResponseDTO();
		
		savedItemResponseDTO.setItemId(savedItem.getItemId());
		savedItemResponseDTO.setItemName(savedItem.getItemName());
		savedItemResponseDTO.setCategory(savedItem.getCategory());
		savedItemResponseDTO.setBrand(savedItem.getBrand());
		savedItemResponseDTO.setPrice(savedItem.getPrice());
		savedItemResponseDTO.setQuantity(savedItem.getQuantity());
 		savedItemResponseDTO.setCategory(savedItem.getCategory());
		savedItemResponseDTO.setDiscount(savedItem.getDiscount());
		savedItemResponseDTO.setRating(savedItem.getRating());
		
		return savedItemResponseDTO;
		
	}
	
	public ItemResponseDTO getItemById(Long id) {
		 
	 Item item = itemRepository.findById(id).get();
	 
	 ItemResponseDTO getItemResponseDTO = new ItemResponseDTO();
	 
	 BeanUtils.copyProperties(item, getItemResponseDTO);
	 
	 return getItemResponseDTO;
	
	}
	
	public List<ItemResponseDTO> getALLItems(){
		
		List<Item> allItems = itemRepository.findAll();
		
		List<ItemResponseDTO> getALLItemsResponseDTO = new ArrayList<ItemResponseDTO>();
		
		for(Item item : allItems) { 
			
			ItemResponseDTO itemsDTO = new ItemResponseDTO();
			
			BeanUtils.copyProperties(item, itemsDTO);
			
			getALLItemsResponseDTO.add(itemsDTO);
		}
		
		return getALLItemsResponseDTO;
	}
	
	public ItemResponseDTO updateItem(Long id, ItemRequestDTO itemRequestDTO) {
	
		Item item = itemRepository.findById(id).get();
		
		BeanUtils.copyProperties(itemRequestDTO, item);
		
		Item savedItem = itemRepository.save(item);
		
		ItemResponseDTO savedItemResponseDTO = new ItemResponseDTO();
 		
		BeanUtils.copyProperties(savedItem, savedItemResponseDTO);
		
		return savedItemResponseDTO;
	}

	public ResponseEntity<String> deleteItem(Long id) {
		
		itemRepository.deleteById(id);
		
		return ResponseEntity.ok("deleted successfully");
	}
		
}
