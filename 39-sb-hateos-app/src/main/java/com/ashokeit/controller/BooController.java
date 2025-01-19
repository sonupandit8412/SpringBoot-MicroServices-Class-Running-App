package com.ashokeit.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.hateoas.Link;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.ashokeit.binding.Book;

@RestController
public class BooController {
	
	@GetMapping(value="/book/{isbn}",produces = "application/json")
	public Book getBookInfo(@PathVariable("isbn") String isbn) {
		
		Book b=new Book(isbn,"Spring",120.23,"Rod johan");
		
		Link withRel = WebMvcLinkBuilder.linkTo(
				 WebMvcLinkBuilder.methodOn(BooController.class)
				.getAllBook())
		        .withRel("All-Books");
		
		b.add(withRel);
		
		return b;
		//http://localhost:8080/book/price?isbn=SBMS
	}
	@GetMapping(value="/books",produces = "application/json")
	public List<Book> getAllBook(){
		Book b1=new Book("isbn-1","Spring",120.23,"Rod johan");
		Book b2=new Book("isbn-2","Java",180.23,"SONA johan");
		Book b3=new Book("isbn-3","Boot",160.23,"Mona johan");

		List<Book> book=new ArrayList<>();
		book.add(b1);
		book.add(b2);
		book.add(b3);
		
//      http://localhost:8080/books
		
		return book;
	}

}
