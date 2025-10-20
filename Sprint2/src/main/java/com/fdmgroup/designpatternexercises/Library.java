package com.fdmgroup.designpatternexercises;

import java.util.Arrays;
import java.util.List;

public class Library {
	private static Library instance;
	private List<Book> books;
	
	private Library() {
		Book book1 = new Book("Title A");
		Book book2 = new Book("Title A");
		Book book3 = new Book("Title A");
		Book book4 = new Book("Title B");
		Book book5 = new Book("Title B");
		Book book6 = new Book("Title B");
		Book book7 = new Book("Title B");
		
		books = Arrays.asList(book1,book2,book3,book4,book5,book6,book7);
		
	}
	
	public synchronized static Library getInstance() {
		if(instance == null)
			instance = new Library();
		return instance;
	}
	
	public Book borrowBook() {
		for(Book b: books) {
			if(!b.isBorrowed()) {
				b.setBorrowed(true);
				return b;
			}
		}
		System.out.println("No book available");
		return null;
		
	}
	public void returnBook(Book book) {		
		for(Book b: books) {
			if(b == book)
				b.setBorrowed(false);
		}
	}
	
	public void booksInfo() {
		for(Book b: books) {
			if(b.isBorrowed())
				System.out.println(b.getTitle()+" is borrowed");
			else
				System.out.println(b.getTitle()+" is available");
		}
	}
}
