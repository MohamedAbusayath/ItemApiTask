package com.example.task.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class Item {

	private Long id;
	
	@NotBlank(message = "Name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
	private String name;
	@NotBlank(message = "Description is required")
	@Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
	private String description;
	
	@Override
	public String toString() {
		return "Item [id=" + id + ", name=" + name + ", description=" + description + "]";
	}

	public Item() {}
	
	public Item(String name,String description) {
		this.name = name;
		this.description = description;
	}
	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	
	
}
