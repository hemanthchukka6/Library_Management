package com.library.library_management_system.service;

import java.util.List;
import java.util.Optional;

import com.library.library_management_system.entity.Book;

public interface BookService {
	Book addbook(Book book);
	List<Book> getAllBooks();
	Optional<Book> getBookById(Long id);
	Book updateBook(Long id, Book book);
	void deleteBook(Long id);
	
}

