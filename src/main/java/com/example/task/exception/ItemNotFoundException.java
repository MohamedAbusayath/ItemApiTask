package com.example.task.exception;

public class ItemNotFoundException extends RuntimeException{

	public ItemNotFoundException(String msg) {
		super(msg);
	}
	
	public ItemNotFoundException(Long id) {
		super("Item not found with id: "+id);
	}
}
