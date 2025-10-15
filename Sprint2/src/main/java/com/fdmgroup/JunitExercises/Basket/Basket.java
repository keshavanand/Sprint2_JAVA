package com.fdmgroup.JunitExercises.Basket;

import java.util.ArrayList;
import java.util.List;

import com.fdmgroup.JunitExercises.Book.Book;

public class Basket {
	private List<Book> books = new ArrayList<>();
		
	public List<Book> getBooksInBasket(){
		return books;
	}
	
	// may not work in feature when we have removeBook method
	public void addBook(Book book) {
		books.add(book);
	}
}

