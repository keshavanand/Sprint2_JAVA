package com.fdmgroup.JunitExercisesTests.Checkout;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.fdmgroup.JunitExercises.Basket.Basket;
import com.fdmgroup.JunitExercises.Book.Book;
import com.fdmgroup.JunitExercises.Checkout.Checkout;

class CheckoutTest {
	private Basket basket;
	private Checkout checkout;
	@BeforeEach
	void setUp() {
		basket = new Basket();
		checkout = new Checkout();
	}

	@Test
	void test_CalculatePrice_ReturnsDoubleZeroPointZeroWhenPassedAnEmptyBasket() {
		double expectedPrice = 0.0;
		
		double actualPrice = checkout.calculatePrice(basket);
		
		assertEquals(expectedPrice, actualPrice);
	}
	
	@Test
	void test_CalculatePrice_ReturnsPriceOfBookInBasket_WhenPassedBasketWithOneBook() {
		double expectedPrice = 4.74;
		
		Book book1 = new Book(4.99);
		basket.addBook(book1);
		
		double actualPrice = checkout.calculatePrice(basket);
		
		assertEquals(expectedPrice, actualPrice);
	}
	
	@Test
	void test_CalculatePrice_ReturnsPriceOfBookInBasket_WhenPassedBasketWithTwoBooks() {
		double expectedPrice = 7.59;
		
		Book book1 = new Book(4.99,123);
		Book book2 = new Book(3.00,1234);

		basket.addBook(book1);
		basket.addBook(book2);
		
		double actualPrice = checkout.calculatePrice(basket);
		
		assertEquals(expectedPrice, actualPrice);
	}
	
	@Test
	void test_CalculatePrice_ReturnsPriceOfBookInBasket_WhenPassedBasketWithThreeBooks() {
		double expectedPrice = 70.50;
		
		Book book1 = new Book(25,123);
		Book book2 = new Book(25,124);
		Book book3 = new Book(25,125);

		basket.addBook(book1);
		basket.addBook(book2);
		basket.addBook(book3);
		
		double actualPrice = checkout.calculatePrice(basket);
		
		assertEquals(expectedPrice, actualPrice);
	}
	
	@Test
	void test_CalculatePrice_ReturnsPriceOfBookInBasket_WhenPassedBasketWithSevenBooks() {
		double expectedPrice = 162.75;
		
		Book book1 = new Book(25,123);
		Book book2 = new Book(25,124);
		Book book3 = new Book(25,125);
		Book book4 = new Book(25,126);
		Book book5 = new Book(25,127);
		Book book6 = new Book(25,128);
		Book book7 = new Book(25,129);

		basket.addBook(book1);
		basket.addBook(book2);
		basket.addBook(book3);
		basket.addBook(book4);
		basket.addBook(book5);
		basket.addBook(book6);
		basket.addBook(book7);

		
		double actualPrice = checkout.calculatePrice(basket);
		
		assertEquals(expectedPrice, actualPrice);
	}
	
	@Test
	void test_CalculatePrice_ReturnsPriceOfBookInBasket_WhenPassedBasketWithTenBooks() {
		double expectedPrice = 82;
		
		Book book1 = new Book(10,12);
		Book book2 = new Book(10,13);
		Book book3 = new Book(10,14);
		Book book4 = new Book(10,15);
		Book book5 = new Book(10,16);
		Book book6 = new Book(10,17);
		Book book7 = new Book(10,18);
		Book book8 = new Book(10,19);
		Book book9 = new Book(10,20);
		Book book10 = new Book(10,21);
		
		basket.addBook(book1);
		basket.addBook(book2);
		basket.addBook(book3);
		basket.addBook(book4);
		basket.addBook(book5);
		basket.addBook(book6);
		basket.addBook(book7);
		basket.addBook(book8);
		basket.addBook(book9);
		basket.addBook(book10);

		
		double actualPrice = checkout.calculatePrice(basket);
		
		assertEquals(expectedPrice, actualPrice);
	}
	
	@Test
	void test_CalculatePrice_ReturnsPriceOfBookInBasket_WhenPassedBasketWithAllUniqueBooks() {
		double expectedPrice = 82;
		
		Book book1 = new Book(10,1234);
		Book book2 = new Book(10,1235);
		Book book3 = new Book(10,1236);
		Book book4 = new Book(10,1237);
		Book book5 = new Book(10,1238);
		Book book6 = new Book(10,1239);
		Book book7 = new Book(10,1240);
		Book book8 = new Book(10,1241);
		Book book9 = new Book(10,1242);
		Book book10 = new Book(10,1243);
		
		basket.addBook(book1);
		basket.addBook(book2);
		basket.addBook(book3);
		basket.addBook(book4);
		basket.addBook(book5);
		basket.addBook(book6);
		basket.addBook(book7);
		basket.addBook(book8);
		basket.addBook(book9);
		basket.addBook(book10);
		
		
		double actualPrice = checkout.calculatePrice(basket);
		
		assertEquals(expectedPrice, actualPrice);

		
	}
	
	@Test
	void test_CalculatePrice_ReturnsPriceOfBookInBasket_WhenPassedBasketWithTwoSameBooks() {
		double expectedPrice = 10;
		
		Book book1 = new Book(10,1234);
		
		basket.addBook(book1);
		basket.addBook(book1);
		
		double actualPrice = checkout.calculatePrice(basket);
		
		assertEquals(expectedPrice, actualPrice);
	}
	
	@Test
	void test_CalculatePrice_ReturnsPriceOfBookInBasket_WhenPassedBasketWithThreeSameBooks() {
		double expectedPrice = 19.80;
		
		Book book1 = new Book(10,1234);
		
		basket.addBook(book1);
		basket.addBook(book1);
		basket.addBook(book1);

		
		double actualPrice = checkout.calculatePrice(basket);
		
		assertEquals(expectedPrice, actualPrice);
	}
	
	@Test
	void test_CalculatePrice_ReturnsPriceOfBookInBasket_WhenPassedBasketWithThreePairOfSameBooks() {
		double expectedPrice = 29.40;
		
		Book book1 = new Book(10,1234);
		Book book2 = new Book(10,1235);
		Book book3 = new Book(10,1236);
		
		basket.addBook(book1);
		basket.addBook(book1);
		basket.addBook(book2);
		basket.addBook(book2);
		basket.addBook(book3);
		basket.addBook(book3);


		
		double actualPrice = checkout.calculatePrice(basket);
		
		assertEquals(expectedPrice, actualPrice);
	}
	

}
