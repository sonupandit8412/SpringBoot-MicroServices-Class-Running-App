package in.ashokeit;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.data.domain.Example;

import in.ashokeit.entity.Employee;
import in.ashokeit.reposetory.EmployeeRepository;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext applicationContext = SpringApplication.run(Application.class, args);
		EmployeeRepository employeeRepository = applicationContext.getBean(EmployeeRepository.class);
	
		Employee emp=new Employee();	
		//set id
		emp.setName("Raja");
		emp.setSalary(45780.36);
		Example<Employee> example = Example.of(emp);
		System.out.println(example);
		List<Employee> findAll = employeeRepository.findAll(example); 
		
		
//		 Employee employee = new Employee();
//	      employee.setName("Raja");
//	      employee.setSalary(45780.36);
//	      Example<Employee> employeeExample = Example.of(employee);
//	      //calling QueryByExampleExecutor#findAll(Example)
//	      Iterable<Employee> employees = employeeRepository.findAll(employeeExample);
	      for (Employee e : findAll) {
	          System.out.println(e);
	      }		
	}
}
