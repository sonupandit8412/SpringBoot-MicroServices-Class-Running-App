package in.ashokeit;

import com.fasterxml.jackson.databind.ObjectMapper;

public class JavaToJsonConvert {

	public static void main(String[] args) throws Exception {
		Book book=new Book();
		
		book.setBookId(501);
		book.setBookName("PYTHON");
		book.setBookPrice(552.923);
		
		//convert book data into jason
		ObjectMapper mapper=new ObjectMapper();
		String json1=mapper.writeValueAsString(book);
		System.out.println(json1);
		
		String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(book);
        System.out.println(json);
		
	}

}
