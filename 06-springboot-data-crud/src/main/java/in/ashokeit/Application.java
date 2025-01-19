package in.ashokeit;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.ashokeit.entity.Employee;
import in.ashokeit.entity.Product;
import in.ashokeit.reposetory.EmployeeRepository;
import in.ashokeit.reposetory.ProductRepo;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext applicationContext = SpringApplication.run(Application.class, args);
		EmployeeRepository employeeRepository = applicationContext.getBean(EmployeeRepository.class);
		System.out.println("Impl Class ::  "+employeeRepository.getClass().getName());
		/*
		Employee emp=new Employee();
		emp.setId(102);
		emp.setName("Naresh IT");
		emp.setSalary(4556.02);
		employeeRepository.save(emp);
		
		Employee e1=new Employee(103,"Raja",45780.36);
		Employee e2=new Employee(104,"Pooja",4785.25);
		Employee e3=new Employee(105,"Mahesh",8956.256);
		
		List list=new ArrayList();
		list.add(e1); list.add(e2); list.add(e3);
		employeeRepository.saveAll(list);
		
		ProductRepo productRepo = applicationContext.getBean(ProductRepo.class);
		Product p=new Product();
		p.setPid(202);
		p.setPname("Wire");
		p.setPrice(500.02);
		productRepo.save(p);
		*/
		//find by id
		Optional<Employee> o = employeeRepository.findById(104);
		if(o.isPresent()) {
			System.out.println(o.get());
		}
		
		//iterate
		Iterable<Employee> findall=employeeRepository.findAll();
		findall.forEach(k->System.out.println(k));
		
		//count
		long count = employeeRepository.count();
		System.out.println("Total Record Available : "+count);
		
		//employee exist or not
		boolean isExists = employeeRepository.existsById(1004);
		System.out.println("Employee Avalable :: "+isExists);
		
		//delete by id
		employeeRepository.deleteById(104);
		
//		System.out.println("++++++++++++++++++++++ Record Saved +++++++++++++++++++");
		
	}

}
