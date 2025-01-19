package in.asokeit.service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.asokeit.utils.DateUtils;

@Service
public class ReportService {
	
	@Autowired
	private DateUtils dateUtils;
	
	public void genrateeport() {
		LocalDate du=dateUtils.getDate();
		System.out.println("Report Generator For :: "+du);
	}

}
