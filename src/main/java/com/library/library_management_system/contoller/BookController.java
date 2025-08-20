package com.library.library_management_system.contoller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.library.library_management_system.entity.Book;
import com.library.library_management_system.service.BookService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/books")
public class BookController {

	@Autowired
	private BookService bookService;
	
	@PostMapping
	 @ResponseStatus(HttpStatus.CREATED)
	public Book addBook(@Valid @RequestBody Book book){
	    return bookService.addbook(book);
	}
	
	@GetMapping
	public ResponseEntity<List<Book>> getAllBooks(){
		 return ResponseEntity.ok(bookService.getAllBooks());	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Book> getBookById(@PathVariable Long id){
		return bookService.getBookById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Book> updateBook(@PathVariable Long id,@Valid @RequestBody Book book) {
	    return ResponseEntity.ok(bookService.updateBook(id, book));
	}
	
	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void deleteBook(@PathVariable long id){
		bookService.deleteBook(id);
		}
}
