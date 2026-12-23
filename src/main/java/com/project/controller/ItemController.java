package com.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.project.dto.AddItemRequestDTO;
import com.project.dto.ItemRequestDTO;
import com.project.dto.ItemResponseDTO;

import com.project.service.impl.ItemServiceImpl;

@RestController
public class ItemController {
	
	@Autowired
	ItemServiceImpl itemService;
	
	
	@PostMapping("/addItem")
	public ItemResponseDTO addItems(@RequestBody AddItemRequestDTO item) {
	
	return itemService.addItemService(item);

}
	@GetMapping("/getItem/{id}")
	public ItemResponseDTO getItemById(@PathVariable Long id) {
		 
		return itemService.getItemById(id);
		
	}
	@GetMapping("/getAll")
	public List<ItemResponseDTO> getALLItems(){
		return itemService.getALLItems();
	}
	
	@PutMapping("/update/{id}")
	public ItemResponseDTO updateItem(@PathVariable Long id, @RequestBody ItemRequestDTO itemRequestDTO) {
		return itemService.updateItem(id, itemRequestDTO);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteItem(@PathVariable Long id) {
		return itemService.deleteItem(id);
 
	}
}