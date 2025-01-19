package com.ashokit.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ashokit.binding.Book;
import com.ashokit.service.BookService;

@RestController
public class BookRestController {

	@Autowired
	private BookService service;
	
	@PostMapping(value="/addBook",consumes = {"application/json"})
	public ResponseEntity<String> addBook(@RequestBody Book book){
		String msg=null;
		boolean isSaved = service.saveBook(book);
		
		if(isSaved) {
			msg="Book Saved...!!";
			return new ResponseEntity<String>(msg,HttpStatus.CREATED);
		}else {
			msg="Faild to save...!!";
			return new ResponseEntity<String>(msg,HttpStatus.BAD_REQUEST);
		}
	}
}
