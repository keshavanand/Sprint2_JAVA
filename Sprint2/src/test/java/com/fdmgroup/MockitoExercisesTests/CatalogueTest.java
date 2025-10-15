package com.fdmgroup.MockitoExercisesTests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.fdmgroup.MockitoExercises.Book;
import com.fdmgroup.MockitoExercises.Catalogue;
import com.fdmgroup.MockitoExercises.ReadItemCommand;
import com.fdmgroup.MockitoExercises.WriteItemCommand;


class CatalogueTest {
	
	private Catalogue catalogue;
	private ReadItemCommand mockReadItemCommand;
	private List<Book> mockBooks;
	private WriteItemCommand mockWriteItemCommand;
	
	@BeforeEach
	void setUp() {
		mockReadItemCommand = mock(ReadItemCommand.class);
		mockWriteItemCommand = mock(WriteItemCommand.class);
		catalogue = new Catalogue(mockReadItemCommand, mockWriteItemCommand);
		
		mockBooks = new ArrayList<>();
		Book mockBook1 = mock(Book.class);
		Book mockBook2 = mock(Book.class);
		
		mockBooks.add(mockBook1);
		mockBooks.add(mockBook2);

	}

	@Test
	void getAllBooks_ReturnsEmptyBookList_IfNoBooksAreInTheCatalogue() {
		int expectedSize = 0;
		
		List<Book> books = catalogue.getAllBooks();
		
		int actualSize = books.size();
		
		assertEquals(expectedSize,actualSize);
		
	}
	
	@Test
	void getAllBooks_CallsReadAllMethodOfReadItemCommand_WhenCalled(){
		
		catalogue.getAllBooks();
		
		verify(mockReadItemCommand, times(1)).readAll();
	}
	
	@Test
	void getAllBooks_ReturnsListOfBooksItReceivesFromReadAllMethodOfReadItemCommand_WhenCalled(){
		when(mockReadItemCommand.readAll()).thenReturn(mockBooks);
		
		List<Book> books = catalogue.getAllBooks();
		
		assertSame(mockBooks,books);
		
		
	}

	@Test
	void addBookMethodOfCatalogue_PassTheBook_To_InsertItemMethod_of_WriteItemCommand_WhenCalled() {
		Book mockBook = mock(Book.class);
		
		catalogue.addBook(mockBook);
		
		verify(mockWriteItemCommand,times(1)).insertItem(mockBook);
	}
	
	@Test
	void addBookMethodIsCalledWithListOfBooks_thanThe_InsertItemMethodOfWriteCommandShouldBeCalled_NTimes_NIsNoOfBooksInList() {
		int size = mockBooks.size();

		catalogue.addBooks(mockBooks);
		
		verify(mockWriteItemCommand, times(size)).insertItem(any(Book.class));
	}
	
	@Test
	void getBookWithISBNIsCalled_ItReturnsBookWithSameISBNValue_From_getItemMethodOfReadItemCommand() {
		Book mockBook = mock(Book.class);

		when(mockBook.getISBN()).thenReturn("12345");
		when(mockWriteItemCommand.getItem(mockBook.getISBN())).thenReturn(mockBook);
		
		Book book = catalogue.getBook(mockBook.getISBN());
		
		assertEquals(book.getISBN(),mockBook.getISBN());
		
	}

	@Test
	void deleteBookMethodOfCatalogue_PassTheBook_To_deleteItemMethod_of_WriteItemCommand_WhenCalled() {
		Book mockBook = mock(Book.class);
		
		catalogue.deleteBook(mockBook);
		
		verify(mockWriteItemCommand,times(1)).deleteItem(mockBook);
	}
	
	@Test
	void deleteAllBooksMoethodOfCatalogue_FirstCall_readAllMethodOfReadItemCommand_thanCall_deleteItemMethodOfWriteItemCommand_onceForEachBookReturnedByReadAllMethod() {
		int size = mockBooks.size();

		when(mockReadItemCommand.readAll()).thenReturn(mockBooks);
		
		catalogue.deleteAll();

				
		verify(mockReadItemCommand,times(1)).readAll();
		verify(mockWriteItemCommand,times(size)).deleteItem(any(Book.class));
	}
}
