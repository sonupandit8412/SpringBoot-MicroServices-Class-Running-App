package com.ashokit;

import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.boot.test.context.SpringBootTest;

import com.ashokit.bins.Calculator;
import com.ashokit.bins.EvenOrOdd;
import com.ashokit.bins.PelindromeCheck;
import com.ashokit.bins.StringUtils;

@SpringBootTest
class ApplicationTests {

	@Test
	public void testAdd() {
		Calculator cal=new Calculator();
 		Integer actualResult = cal.add(10, 20);
		Integer expectedResult=30;
		
		assertEquals(expectedResult, actualResult);
	}
	
	@ParameterizedTest
	@ValueSource(strings= {"racar","radar","madem","liril","sonu"})
	public void testPelindrome(String str) {
		PelindromeCheck pc=new PelindromeCheck();
		boolean pelindrome = pc.isPelindrome(str);
		assertTrue(pelindrome);
	}
	
	@ParameterizedTest
	@CsvFileSource(resources = "/data.csv", numLinesToSkip = 1)
	public void evenOrOddTest(String input,String expected) {
		EvenOrOdd ev=new EvenOrOdd();
//		System.out.println(input);
		String evenOrOdd = ev.evenOrOdd(Integer.parseInt(input));
		System.out.println(evenOrOdd);
		assertEquals(expected, evenOrOdd);
	}
	
	@Test
	public void testConvertToInt() {
		String st=null;
		assertThrows(IllegalArgumentException.class, ()-> StringUtils.convertToInt(st));
	}

}
