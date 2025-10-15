package com.fdmgroup.MockitoExercises;

import java.util.List;

public class Catalogue{
	
	private List<Book> books;
	private ReadItemCommand readItemCommand;
	private WriteItemCommand writeItemCommand;
	
	public Catalogue(ReadItemCommand readItemCommand, WriteItemCommand writeItemCommand) {
		this.setReadItemCommand(readItemCommand);
		this.setWriteItemCommand(writeItemCommand);
	}
	
	public ReadItemCommand getReadItemCommand() {
		return readItemCommand;
	}

	public void setReadItemCommand(ReadItemCommand readItemCommand) {
		this.readItemCommand = readItemCommand;
	}
	
	

	public WriteItemCommand getWriteItemCommand() {
		return writeItemCommand;
	}

	public void setWriteItemCommand(WriteItemCommand writeItemCommand) {
		this.writeItemCommand = writeItemCommand;
	}
	
	public List<Book> getAllBooks(){
		books = readItemCommand.readAll();
		return books;
	}

	public void addBook(Book book) {
		writeItemCommand.insertItem(book);
	}

	public void addBooks(List<Book> Books) {
		for(Book book: Books) {
			writeItemCommand.insertItem(book);
		}
	}

	public Book getBook(String isbn) {
		return writeItemCommand.getItem(isbn);
	}

	public void deleteBook(Book book) {
		writeItemCommand.deleteItem(book);
	}

	public void deleteAll() {
		books = readItemCommand.readAll();
		
		for(Book book: books) {
			writeItemCommand.deleteItem(book);
		}
	}
}
