package com.hpcl;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.text.SimpleDateFormat;
import java.util.Date;
@SpringBootApplication
public class DevelopementTaskOverviewApplication {

	public static void main(String[] args) {
		SpringApplication.run(DevelopementTaskOverviewApplication.class, args);
		System.out.println("DevelopementTaskOverviewApplication.class--> Running");
		
		Date currentDate = new Date();
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
        String formattedDate = dateFormat.format(currentDate);
        
        System.out.println("Formatted Date: " + formattedDate);
	}

}
