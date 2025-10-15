package com.fdmgroup.JunitExercises.Checkout;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.fdmgroup.JunitExercises.Basket.Basket;
import com.fdmgroup.JunitExercises.Book.Book;

public class Checkout {
	
	public double calculatePrice(Basket basket) {
		double price = 0.0;
		List<Book> books = basket.getBooksInBasket();
		
		for(Book book: books) {
			price +=book.getPrice();
		}
		
		price = price - calculateDiscount(books,price);
        BigDecimal bd = BigDecimal.valueOf(price).setScale(2, RoundingMode.HALF_UP);

		return bd.doubleValue();
	}
	
	private double calculateDiscount(List<Book> books, double price) {
		double discount = 0.0;
		
		int noOfBooks = books.size();
		int discountPercentage = (noOfBooks/3);
		Set<Book> multipleBooks = isBasketUnique(books);
		
		if (noOfBooks >=10) discountPercentage +=10;
		if (multipleBooks.isEmpty()) discountPercentage +=5;
		else {
			for(Book book: multipleBooks) {
				double uniqueDiscount = book.getPrice();
				discount +=uniqueDiscount;
				price -=uniqueDiscount;
			}
		}
		
		
		return discount + ((price * discountPercentage) / 100);
	}
	
	private Set<Book> isBasketUnique(List<Book> books) {
		Set<Book> uniqueSet = new HashSet<>();
		Set<Book> multipleBooks = new HashSet<>();
		
		for(Book book: books) {
			if (!uniqueSet.add(book)) {
				multipleBooks.add(book);
			}
		}
		
		return multipleBooks;
	}
}
