package in.asokeit.beans;

import org.springframework.stereotype.Component;

@Component("pdf")
public class PdfReport implements IReports{
	
	public PdfReport() {
		System.out.println("PdfReport.PdfReport()::Constructor");
	}

	@Override
	public void generate() {
		System.out.println("Pdf Report Generating.....!!");
		
	}

}
