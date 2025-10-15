package com.fdmgroup.JunitExercises.Book;

import java.util.Objects;

public class Book {
	private double price;
	private long ISBN; 
	
	public Book() {
		
	}
	
	public Book(double price) {
		this.setPrice(price);
	}
	
	public Book(double price, long ISBN) {
		this.setISBN(ISBN);
		this.price = price;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public void setISBN(long iSBN) {
		ISBN = iSBN;
	}

	@Override
	public int hashCode() {
		return Objects.hash(ISBN);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Book other = (Book) obj;
		return ISBN == other.ISBN;
	}
	
}
