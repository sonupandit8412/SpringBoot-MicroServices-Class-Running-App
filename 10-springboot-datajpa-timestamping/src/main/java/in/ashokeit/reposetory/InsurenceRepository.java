package in.ashokeit.reposetory;

import java.io.Serializable;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ashokeit.entity.InsurencePlan;

public interface InsurenceRepository extends JpaRepository<InsurencePlan, Serializable>{
	
	

}
