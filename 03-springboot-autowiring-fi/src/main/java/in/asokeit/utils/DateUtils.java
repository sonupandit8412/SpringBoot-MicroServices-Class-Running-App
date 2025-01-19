package in.asokeit.utils;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

@Component
public class DateUtils {
	
	public DateUtils() {
		System.out.println("DateUtils.DateUtils()");
	}

	public LocalDate getDate() {
		LocalDate date = LocalDate.now();
//		System.out.println(date);
		return date;
	}
}
