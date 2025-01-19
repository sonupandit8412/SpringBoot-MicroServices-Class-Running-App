package in.ashokeit.reposetory;

import java.io.Serializable;

import org.springframework.data.repository.CrudRepository;

import in.ashokeit.entity.Employee;

public interface EmployeeRepository extends CrudRepository<Employee, Serializable>{

}
