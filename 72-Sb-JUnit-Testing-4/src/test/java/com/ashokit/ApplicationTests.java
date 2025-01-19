package com.ashokit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import com.ashokit.bins.Calculator;

@SpringBootTest
class ApplicationTests {
	
	private static Calculator cal=null;
	
	@BeforeClass
	public static void init() {
		Calculator cal=new Calculator();
	}
	
	@AfterClass
	public static void destroy() {
		cal=null;
	}

	@Test
	public void testAdd() {
		Calculator cal=new Calculator();
 		Integer actualResult = cal.add(10, 20);
		Integer expectedResult=30;
		
		assertEquals(expectedResult, actualResult);
	}
	
	@Test
	public void testMultily() {
		Calculator cal=new Calculator();
 		Integer actualResult = cal.multiply(10, 20);
		Integer expectedResult=200;
		
		assertEquals(expectedResult, actualResult);
	}

}
