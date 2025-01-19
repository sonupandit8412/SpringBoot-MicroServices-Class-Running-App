package in.ashokeit.runner;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class AppRunner implements ApplicationRunner{

	@Override
	public void run(ApplicationArguments args) throws Exception {
        System.out.println("I am applicaation runner");	
        
        ApplicationRunner appRunner=(obj)->{
        	System.out.println("I am from app runner using lembada...!");
        };
        appRunner.run(null);
	}

}
