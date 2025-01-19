package in.ashokeit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import in.ashokeit.entity.Address;
import in.ashokeit.entity.Employee;
import in.ashokeit.reposetory.AddressReposetory;
import in.ashokeit.reposetory.EmployeeRepository;

@Service
public class EmployeeService {
	
	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Autowired
	private AddressReposetory addressReposetory;
	
	@Transactional(rollbackFor = Exception.class)
	public void saveData() { 
		Employee emp=new Employee();
		emp.setId(205);
		emp.setName("KK");
		emp.setSalary(8500);
		employeeRepository.save(emp);
		
		int n=10/0;
		
		Address add=new Address();
		add.setAddrId(505);
		add.setId(205);
		add.setCity("Hyd");
		add.setState("TN");
		add.setCountry("India");
		addressReposetory.save(add);
	}

}
