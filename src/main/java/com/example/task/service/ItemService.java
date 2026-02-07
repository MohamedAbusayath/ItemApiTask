package com.example.task.service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.example.task.exception.ItemNotFoundException;
import com.example.task.model.Item;

@Service
public class ItemService {

	  private final List<Item> items = new ArrayList<Item>();
	  
	  private final AtomicLong idCounter=new AtomicLong(1);
	  public ItemService() {
		  addSampleData();
	  }
	  
	  public Item addItem(Item item) {
		  Item newItem = new Item();
		  long id= idCounter.getAndIncrement();
		  newItem.setId(id);
		  newItem.setName(item.getName());
		  newItem.setDescription(item.getDescription());
		  items.add(newItem);
		  return newItem;
	  }
	  
	  public Item getItemById(Long id) {
		  return items.stream()
				  .filter(item -> item.getId().equals(id))
				  .findFirst()
				  .orElseThrow(()-> new ItemNotFoundException(id));
	  }
	  
	  public List<Item> getAllItems() {
	        return new ArrayList<>(items);
	    }
	  
	  private void addSampleData() {
		  addItem(new Item("Laptop","High-performance laptop"));
		  addItem(new Item("Wireless Mouse","Bluetooth wireless mouse"));
	  }
}
