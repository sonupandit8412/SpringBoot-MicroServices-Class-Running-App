package com.ashokit.rest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import com.ashokit.binding.Book;
import com.ashokit.service.BookService;
import com.fasterxml.jackson.databind.ObjectMapper;

@WebMvcTest(value=BookRestController.class)
public class BookRestControllerTest {

    @MockBean
	private BookService service;
	
	@Autowired
	private MockMvc mockMvc;
	
	@Test
	public void testBookAdd() throws Exception {
		when(service.saveBook(ArgumentMatchers.any())).thenReturn(true);
		
		Book b=new Book(101,"Java",102.35);
		ObjectMapper mapper=new ObjectMapper(); //convert java obj to json
	   	String bookJson = mapper.writeValueAsString(mapper);
	   	
	   	MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.post("/addBook")
	   	                      .contentType(MediaType.APPLICATION_JSON)
	   	                      .content(bookJson);
	   	
	   	ResultActions perform = mockMvc.perform(requestBuilder);
	   	MvcResult andReturn = perform.andReturn();
	   	MockHttpServletResponse response = andReturn.getResponse();
	   	int status = response.getStatus();
	   	System.out.println(status);
	   	assertEquals(201, status);
	}
	
	@Test
	public void testBookAdd1() throws Exception {
		when(service.saveBook(ArgumentMatchers.any())).thenReturn(false);
		
		Book b=new Book(101,"Java",102.35);
		ObjectMapper mapper=new ObjectMapper(); //convert java obj to json
	   	String bookJson = mapper.writeValueAsString(mapper);
	   	
	   	MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.post("/addBook")
	   	                      .contentType(MediaType.APPLICATION_JSON)
	   	                      .content(bookJson);
	   	
	   	ResultActions perform = mockMvc.perform(requestBuilder);
	   	MvcResult andReturn = perform.andReturn();
	   	MockHttpServletResponse response = andReturn.getResponse();
	   	int status = response.getStatus();
	   	System.out.println(status);
	   	assertEquals(400, status);
	}
}
