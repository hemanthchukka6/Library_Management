package com.library.library_management_system.service.implementation;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.library.library_management_system.entity.Book;
import com.library.library_management_system.exception.ResourceNotFoundException;
import com.library.library_management_system.repository.BookRepository;
import com.library.library_management_system.service.BookService;

@Service
public class BookServiceImpl implements BookService {

	@Autowired
	private BookRepository bookRepository;
	
	@Override
	public Book addbook(Book book) {
		return bookRepository.save(book);
	}

	@Override
	public List<Book> getAllBooks() {
		return bookRepository.findAll();
	}

	@Override
	public Optional<Book> getBookById(Long id) {
	    return Optional.of(bookRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id)));
	}

	@Override
	public Book updateBook(Long id, Book bookDetails) {
	    Book book = bookRepository.findById(id)
	        .orElseThrow(() -> new RuntimeException("Book not found with id " + id));
	    
	    book.setTitle(bookDetails.getTitle());
	    book.setAuthor(bookDetails.getAuthor());
	    
	    return bookRepository.save(book);
	}
	
	@Override
	public void deleteBook(Long id) {
		bookRepository.deleteById(id);
	}


}
