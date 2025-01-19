package in.asokeit.Service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import in.asokeit.beans.IReports;

@Service
public class ReportService {
	
	
	private IReports iReports;
	
	public ReportService(@Qualifier("pdf") IReports iReports) {
		System.out.println("ReportService.ReportService()::Constructor");
		this.iReports=iReports;
	}
	
	public void generateReport() { 
		iReports.generate();
		System.out.println("Report Generation Completed....!");
	}

}
