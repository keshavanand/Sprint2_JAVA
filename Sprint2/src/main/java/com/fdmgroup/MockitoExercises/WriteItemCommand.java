package com.fdmgroup.MockitoExercises;

public interface WriteItemCommand {

	void insertItem(Book book);

	Book getItem(String isbn);

	void deleteItem(Book book);
	
}
