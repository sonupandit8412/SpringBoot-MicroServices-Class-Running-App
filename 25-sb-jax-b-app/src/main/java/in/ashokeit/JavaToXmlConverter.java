package in.ashokeit;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;

public class JavaToXmlConverter {

	public static void main(String[] args) throws Exception {

         Book b=new Book();
         b.setBookId(201);
         b.setBookName("PYTHON");
         b.setBookPrice(785.25);
          
         JAXBContext contextObj = JAXBContext.newInstance(Book.class);
         Marshaller marshaller = contextObj.createMarshaller();
         marshaller.marshal(b, System.out);
         System.out.println(b);
	}

}
