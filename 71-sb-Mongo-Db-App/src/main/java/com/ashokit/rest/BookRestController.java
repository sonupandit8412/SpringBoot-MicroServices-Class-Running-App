package com.ashokit.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ashokit.entity.Book;
import com.ashokit.repo.BookRepository;

@RestController
public class BookRestController {

	@Autowired
	private BookRepository repo;
	
	@PostMapping("/book")
	public ResponseEntity<String> addBook(@RequestBody Book book){
		repo.save(book);
		return new ResponseEntity<>("Book Saved",HttpStatus.OK);
	}
	
	@GetMapping("/books")
	public List<Book> getBooks(){
		return repo.findAll();		
	}
	
	@GetMapping("/book/{bookId}")
	public Book getBookById(@PathVariable Integer bookId) {
		return repo.findByBookId(bookId);
	}
	
	@DeleteMapping("/book/{id}")
	public String deleteByBookId(@PathVariable String id) {
		repo.deleteById(id);
		return "Deleted Sucessfully...!! - "+id;
	}
}









