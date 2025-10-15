package com.fdmgroup.JunitExercisesTests.Basket;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.fdmgroup.JunitExercises.Basket.Basket;
import com.fdmgroup.JunitExercises.Book.Book;

class BasketTest {
	private Basket basket;
	
	@BeforeEach
	void setUp() {
		basket = new Basket();
	}

	@Test
	void test_GetBooksInBasket_ReturnsEmptyBookList_IfNoBooksHaveBeenAdded() {
		//Arrange
		int expectedSize = 0;
		//Act
		List<Book> books = basket.getBooksInBasket();
		int actualSize = books.size();
		//Assert
		assertEquals(expectedSize,actualSize);
	}
	
	@Test
	void test_GetBooksInBasket_ReturnsArrayOfLengthOne_AfterAddBookMethodIsCalledWithOneBook() {
		int expectedArrayLength = 1;
		Book book = new Book();
		
		basket.addBook(book);
		int actualArrayLength = basket.getBooksInBasket().size();
		
		assertEquals(expectedArrayLength, actualArrayLength);
	}
	
	@Test
	void test_GetBooksInBasket_ReturnsArrayOfLengthTwo_AfterAddBookMethodIsCalledTwiceWithBook() {
		int expectedArrayLength = 2;
		Book book1 = new Book();
		Book book2 = new Book();
		
		basket.addBook(book1);
		basket.addBook(book2);
		int actualArrayLength = basket.getBooksInBasket().size();
		
		assertEquals(expectedArrayLength, actualArrayLength);
	}

}
