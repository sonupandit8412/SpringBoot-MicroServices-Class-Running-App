package in.ashokeit.reposetory;

import java.io.Serializable;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.QueryByExampleExecutor;
import org.springframework.stereotype.Repository;

import in.ashokeit.entity.Employee;
@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Serializable>{

	
	
}
