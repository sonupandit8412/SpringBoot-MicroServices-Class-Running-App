package com.ashokit.repo;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.ashokit.entity.Book;

public interface BookRepository extends MongoRepository<Book, String>{

	Book findByBookId(Integer bookId);

}
