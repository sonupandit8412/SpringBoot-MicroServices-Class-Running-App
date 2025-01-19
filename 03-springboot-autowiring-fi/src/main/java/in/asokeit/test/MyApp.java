package in.asokeit.test;

import java.lang.reflect.Field;

public class MyApp {

	public static void main(String[] args) throws Exception {
		//loading class using class.forName
		Class<?> clz = Class.forName("in.asokeit.test.Demo");
		
		//creating object for an class
		Object obj=clz.newInstance();
		
		//Getting field declared in the class 
		Field fields = clz.getDeclaredField("age");
		
		//making private variable out side of class also
		fields.setAccessible(true);
		
		//setting value to variable
		fields.set(obj, 30);
		
		//getting value from the variable
		System.out.println("Age : "+fields.get(obj));
	}
}
