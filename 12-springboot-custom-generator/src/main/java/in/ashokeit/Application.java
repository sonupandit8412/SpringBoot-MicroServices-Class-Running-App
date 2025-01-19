package in.ashokeit;

import java.util.Date;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.ashokeit.Entity.OrderDetailsEntity;
import in.ashokeit.reposetory.OrderDetailsReposetory;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
	    OrderDetailsReposetory reposetory = context.getBean(OrderDetailsReposetory.class);
		
	    OrderDetailsEntity et=new OrderDetailsEntity();
	    et.setOrderBy("Sonu");
	    et.setOrderPalceDate(new Date());
	    
	    OrderDetailsEntity save = reposetory.save(et);
	    System.out.println(save);
	}

}
