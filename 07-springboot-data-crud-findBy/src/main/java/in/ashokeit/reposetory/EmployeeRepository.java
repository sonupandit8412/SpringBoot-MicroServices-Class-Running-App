package in.ashokeit.reposetory;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import in.ashokeit.entity.Employee;
@Repository
public interface EmployeeRepository extends CrudRepository<Employee, Integer>{

	public List<Employee> findByName(String name);
	
	public List<Employee> findBySalary(double salary);
	
	public List<Employee> findByNameAndSalary(String name,double salary);
	
	public List<Employee> findBySalaryGreaterThan(double salary);
	
	public List<Employee> findByNameIn(List<String> name);
	
	@Query("select salary from Employee where name= :name")
	double findSalaryByName(String name);
	
	@Query(value="select count(*) from emp_tab",nativeQuery = true)
	public Integer getCount();
	
}
