package in.ashokeit;

import java.util.Arrays;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.ashokeit.entity.Employee;
import in.ashokeit.reposetory.EmployeeRepository;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext applicationContext = SpringApplication.run(Application.class, args);
		EmployeeRepository employeeRepository = applicationContext.getBean(EmployeeRepository.class);
	
		List<Employee> name = employeeRepository.findByName("Raja");
		System.out.println(name);
		
		List<Employee> sal = employeeRepository.findBySalary(8956.26);
		System.out.println(sal);
		
		List<Employee> findByNameAndSalary = employeeRepository.findByNameAndSalary("Mahesh",8956.26);
		System.out.println(findByNameAndSalary);
		
		List<Employee> greaterThen = employeeRepository.findBySalaryGreaterThan(100);
		greaterThen.forEach(emp->{
			System.out.println(emp);
		});
		
		List<Employee> findByNameIn = employeeRepository.findByNameIn(Arrays.asList("Raja","Mahesh","Juhi"));
		findByNameIn.forEach(emp->{
			System.out.println(emp);
		});
		
		double salary = employeeRepository.findSalaryByName("Mahesh");
		System.out.println("Mahesh : "+salary);
		
		Integer count = employeeRepository.getCount();
		System.out.println("COUNT : "+count);
	}
}
