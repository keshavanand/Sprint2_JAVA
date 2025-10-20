package com.fdmgroup.designpatternexercises;

public class LibraryRunner {

	public static void main(String[] args) {
		Library library = Library.getInstance();
		
		library.booksInfo();
		System.out.println("");

		Book book1 = library.borrowBook();
		Book book2 = library.borrowBook();
		
		library.booksInfo();
		
		System.out.println("");
		
		library.returnBook(book2);
		
		library.booksInfo();

		library.borrowBook();
		library.borrowBook();
		library.borrowBook();
		library.borrowBook();
		library.borrowBook();
		library.borrowBook();
		library.borrowBook();
		library.borrowBook();
	}
}
