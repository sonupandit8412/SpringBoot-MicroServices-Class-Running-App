package com.ashokit.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.mongodb.lang.NonNull;
@Document
public class Book {
	
	@Id
	private String id;
	
	@NonNull
	private Integer bookId;
	
	@NonNull
	private String bookName;
	
	@NonNull
	private String bookAuhor;
	
	@NonNull
	private Double bookCost;

	public Book() {
		super();
	}

	public Book(String id, Integer bookId, String bookName, String bookAuhor, Double bookCost) {
		super();
		this.id = id;
		this.bookId = bookId;
		this.bookName = bookName;
		this.bookAuhor = bookAuhor;
		this.bookCost = bookCost;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public Integer getBookId() {
		return bookId;
	}

	public void setBookId(Integer bookId) {
		this.bookId = bookId;
	}

	public String getBookName() {
		return bookName;
	}

	public void setBookName(String bookName) {
		this.bookName = bookName;
	}

	public String getBookAuhor() {
		return bookAuhor;
	}

	public void setBookAuhor(String bookAuhor) {
		this.bookAuhor = bookAuhor;
	}

	public Double getBookCost() {
		return bookCost;
	}

	public void setBookCost(Double bookCost) {
		this.bookCost = bookCost;
	}

	@Override
	public String toString() {
		return "Book [id=" + id + ", bookId=" + bookId + ", bookName=" + bookName + ", bookAuhor=" + bookAuhor
				+ ", bookCost=" + bookCost + "]";
	}
	
	

}
