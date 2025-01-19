package in.asokeit.beans;

import org.springframework.stereotype.Component;

@Component("excel")
public class ExelReport implements IReports{

	public ExelReport() {
		System.out.println("ExelReport.ExelReport()::Conctructor");
	}
	
	@Override
	public void generate() {
          System.out.println("Excel Report Genereting......!!");		
	}

}
