package in.ashokeit.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import in.ashokeit.response.Book;

@RestController
public class BookRestController {
	
	@GetMapping("/book")
	public Book getBook() {
		Book b=new Book(101,"Java",1021.35);
		return b;
	}

}
